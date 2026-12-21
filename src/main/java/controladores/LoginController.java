package controladores;

import java.io.IOException;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Controlador de la ventana V01, inicio de sesión (CU01).
 */
public class LoginController {

    @FXML
    private Label lblUsuario;
    @FXML
    private Label lblContrasena;
    @FXML
    private Label lblError;
    @FXML
    private TextField txtUsuario;
    @FXML
    private PasswordField txtContrasena;

    /**
     * Enlaza cada etiqueta con su campo para que funcione el mnemónico.
     */
    @FXML
    private void onSalir(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    private void onAyuda(ActionEvent event) {
        Ayuda.mostrar("Ayuda", "Escribe tu usuario y contraseña y pulsa Intro. Si eres un dueño nuevo, regístrate. También puedes sacar turno con tu DNI.");
    }

    @FXML
    private void onAcercaDe(ActionEvent event) {
        Ayuda.mostrar("Acerca de", "TOLOTOLOPET. Equipo: Inés, Anartz, Eneko y Asier.");
    }

    @FXML
    private void initialize() {
        lblUsuario.setLabelFor(txtUsuario);
        lblContrasena.setLabelFor(txtContrasena);
    }

    @FXML
    private void onIniciarSesion(ActionEvent event) {
        lblError.setText("");
        String usuario = txtUsuario.getText().trim();
        String contrasena = txtContrasena.getText();

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            lblError.setText("Escribe el usuario y la contraseña.");
            return;
        }

        String rol = buscarRol(usuario, contrasena);
        if (rol == null) {
            lblError.setText("Usuario o contraseña incorrectos.");
            return;
        }

        try {
            if (rol.equals("administrador") && !verificarSegundoFactor()) {
                return;
            }
            String ruta = "";
            switch (rol) {
                case "administrador":
                    if (!verificarSegundoFactor()) {
                        return;
                    }
                    ruta = "/vistas/administrador.fxml";
                    break;
                case "recepcion":
                    ruta = "/vistas/registrarMascota.fxml";
                    break;
                case "veterinario":
                    ruta = "/vistas/veterinario.fxml";
                    break;
                case "dueno":
                    ruta = "/vistas/dueno.fxml";
                    break;
            }

            cambiarVentana(ruta);
            Parent raiz = FXMLLoader.load(getClass().getResource("/vistas/" + rol + ".fxml"));
            txtUsuario.getScene().setRoot(raiz);
        } catch (IOException e) {
            lblError.setText("No se ha podido abrir la ventana.");
        }
    }

    @FXML
    private void onRegistrarme(ActionEvent event) {
        cambiarVentana("/vistas/registro.fxml");
    }

    @FXML
    private void onSacarTurno(ActionEvent event) {
        cambiarVentana("/vistas/sacar_turno.fxml");
    }

    private String buscarRol(String usuario, String contrasena) {
        if (!contrasena.equals("1234")) {
            return null;
        }
        switch (usuario) {
            case "admin":
                return "administrador";
            case "recepcion":
                return "recepcion";
            case "vet":
                return "veterinario";
            case "dueno":
                return "dueno";
            default:
                return null;
        }
    }

    private boolean verificarSegundoFactor() throws IOException {
        FXMLLoader cargador = new FXMLLoader(getClass().getResource("/vistas/verificacion2fa.fxml"));
        Parent raiz = cargador.load();

        Stage modal = new Stage();
        modal.setTitle("Verificación en dos pasos");
        modal.initModality(Modality.APPLICATION_MODAL);
        modal.initOwner(txtUsuario.getScene().getWindow());
        modal.setScene(new Scene(raiz));
        modal.showAndWait();

        Verificacion2faController controlador = cargador.getController();
        return controlador.isVerificado();
    }

    private void cambiarVentana(String ruta) {
        try {
            Parent raiz = FXMLLoader.load(getClass().getResource(ruta));
            txtUsuario.getScene().setRoot(raiz);
        } catch (IOException e) {
            lblError.setText("No se ha podido abrir la ventana.");
        }
    }
}
