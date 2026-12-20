package controladores;

import java.io.IOException;
import java.net.URL;

import modelo.Administrador;
import modelo.Administrativo;
import modelo.AuthException;
import modelo.AuthService;
import modelo.Empleado;
import modelo.Veterinario;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Controlador de la ventana de inicio de sesión (CU01).
 * <p>
 * Flujo: usuario y contraseña; si el empleado es administrador se pide además
 * el código 2FA antes de abrir su menú. El tipo de usuario se deduce de la
 * clase de la entidad devuelta por el servicio.
 * <p>
 * Pendiente: inicio de sesión del dueño cuando exista su entidad.
 */
public class LoginController {

    private static final String PATRON_CODIGO_2FA = "\\d{6}";

    @FXML
    private TextField txtUsuario;
    @FXML
    private PasswordField txtContrasena;
    @FXML
    private VBox boxDosFa;
    @FXML
    private TextField txtCodigo2fa;
    @FXML
    private Label lblError;
    @FXML
    private Button btnEntrar;
    @FXML
    private Button btnRegistro;

    private final AuthService authService = new AuthService();

    /**
     * Administrador pendiente de confirmar con 2FA; {@code null} si no se está
     * en ese paso.
     */
    private Administrador adminPendiente2fa;

    /**
     * Inicializa la ventana: sin mensaje de error y foco en el usuario.
     */
    @FXML
    private void initialize() {
        ocultarError();
        Platform.runLater(new Runnable() {
            @Override
            public void run() {
                txtUsuario.requestFocus();
            }
        });
    }

    /**
     * Botón «Iniciar sesión» (también con Intro, es el botón por defecto).
     */
    @FXML
    private void onIniciarSesion() {
        ocultarError();
        if (adminPendiente2fa == null) {
            validarCredenciales();
        } else {
            validarCodigo2fa();
        }
    }

    /**
     * Botón «Registrarme como dueño»: abre el registro (CU03) en ventana modal.
     */
    @FXML
    private void onRegistrar() {
        ocultarError();
        try {
            URL vista = getClass().getResource("/vistas/registro.fxml");
            Parent raiz = new FXMLLoader(vista).load();
            Stage ventana = new Stage();
            ventana.setTitle("Registro de dueño");
            ventana.initModality(Modality.APPLICATION_MODAL);
            ventana.initOwner(btnRegistro.getScene().getWindow());
            ventana.setScene(new Scene(raiz));
            ventana.showAndWait();
        } catch (IOException e) {
            mostrarError("No se ha podido abrir el registro.", null);
        }
    }

    private void validarCredenciales() {
        String usuario = txtUsuario.getText().trim();
        String contrasena = txtContrasena.getText();

        if (usuario.isEmpty()) {
            mostrarError("Introduce tu usuario.", txtUsuario);
            return;
        }
        if (contrasena.isEmpty()) {
            mostrarError("Introduce tu contraseña.", txtContrasena);
            return;
        }

        try {
            Empleado empleado = authService.autenticar(usuario, contrasena);
            if (empleado instanceof Administrador) {
                activarPaso2fa((Administrador) empleado);
            } else {
                abrirMenu(empleado);
            }
        } catch (AuthException e) {
            mostrarError(mensajeDe(e), txtContrasena);
            txtContrasena.clear();
        }
    }

    private void validarCodigo2fa() {
        String codigo = txtCodigo2fa.getText().trim();

        if (codigo.isEmpty()) {
            mostrarError("Introduce el código 2FA.", txtCodigo2fa);
            return;
        }
        if (!codigo.matches(PATRON_CODIGO_2FA)) {
            mostrarError("El código 2FA debe tener 6 dígitos.", txtCodigo2fa);
            return;
        }

        try {
            authService.verificarCodigo2fa(adminPendiente2fa, codigo);
            abrirMenu(adminPendiente2fa);
        } catch (AuthException e) {
            mostrarError(mensajeDe(e), txtCodigo2fa);
            txtCodigo2fa.clear();
        }
    }

    private void activarPaso2fa(Administrador admin) {
        adminPendiente2fa = admin;
        txtUsuario.setDisable(true);
        txtContrasena.setDisable(true);
        boxDosFa.setVisible(true);
        boxDosFa.setManaged(true);
        txtCodigo2fa.requestFocus();
    }

    /**
     * Abre el menú que corresponde al tipo de empleado autenticado. Convención:
     * {@code vistas/menu_<tipo>.fxml}, con tipo = administrador, administrativo
     * o veterinario.
     */
    private void abrirMenu(Empleado empleado) {
        String tipo = tipoDe(empleado);
        URL vista = null;
        if (tipo != null) {
            vista = getClass().getResource("/vistas/menu_" + tipo + ".fxml");
        }
        if (vista == null) {
            mostrarError("El menú de este perfil todavía no está disponible.", null);
            return;
        }
        try {
            Parent raiz = new FXMLLoader(vista).load();
            Stage ventana = (Stage) btnEntrar.getScene().getWindow();
            ventana.setScene(new Scene(raiz));
            ventana.setTitle("TOLOTOLOPET");
        } catch (IOException e) {
            mostrarError("No se ha podido abrir el menú.", null);
        }
    }

    /**
     * El tipo de usuario se deduce de la clase de la entidad (no hay atributo
     * rol).
     */
    private String tipoDe(Empleado empleado) {
        if (empleado instanceof Administrador) {
            return "administrador";
        }
        if (empleado instanceof Administrativo) {
            return "administrativo";
        }
        if (empleado instanceof Veterinario) {
            return "veterinario";
        }
        return null;
    }

    private String mensajeDe(AuthException e) {
        switch (e.getMotivo()) {
            case CREDENCIALES:
                return "Usuario o contraseña incorrectos.";
            case CODIGO_2FA:
                return "El código 2FA no es correcto.";
            case SIN_CONEXION:
                return "No hay conexión con la base de datos. Inténtalo más tarde.";
            default:
                return "No se ha podido iniciar sesión.";
        }
    }

    private void mostrarError(String mensaje, Control campo) {
        lblError.setText(mensaje);
        lblError.setVisible(true);
        lblError.setManaged(true);
        if (campo != null) {
            campo.requestFocus();
        }
    }

    private void ocultarError() {
        lblError.setText("");
        lblError.setVisible(false);
        lblError.setManaged(false);
    }
}
