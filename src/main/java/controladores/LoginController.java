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
            String ruta = "";
            String titulo = "TOLOTOLOPET";
            switch (rol) {
                case "administrador":
                    if (!verificarSegundoFactor()) {
                        return;
                    }
                    ruta = "/vistas/administrador.fxml";
                    titulo = "TOLOTOLOPET - Administrador";
                    break;
                case "recepcion":
                    ruta = "/vistas/recepcionista.fxml";
                    titulo = "TOLOTOLOPET - Recepción";
                    break;
                case "veterinario":
                    ruta = "/vistas/veterinario.fxml";
                    titulo = "TOLOTOLOPET - Veterinario";
                    break;
                case "dueno":
                    ruta = "/vistas/dueno.fxml";
                    titulo = "TOLOTOLOPET - Dueño";
                    break;
            }
            abrirNuevaVentana(ruta, titulo);
        } catch (IOException e) {
            lblError.setText("No se ha podido abrir la ventana.");
            e.printStackTrace();
        }
    }

    @FXML
    private void onRegistrarme(ActionEvent event) {
        abrirNuevaVentana("/vistas/registro.fxml", "TOLOTOLOPET - Registro");
    }

    @FXML
    private void onSacarTurno(ActionEvent event) {
        abrirNuevaVentana("/vistas/sacar_turno.fxml", "TOLOTOLOPET - Sacar turno");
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

private void abrirNuevaVentana(String ruta, String titulo) {
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
        Parent raiz = loader.load();

        Stage nuevaVentana = new Stage();
        nuevaVentana.setTitle(titulo);
        nuevaVentana.setScene(new Scene(raiz));
        
        nuevaVentana.show();

    } catch (IOException e) {
        lblError.setText("No se ha podido abrir la ventana.");
        e.printStackTrace();
    }
}
}
