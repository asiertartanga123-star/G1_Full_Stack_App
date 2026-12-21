package controladores;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/** Controlador de la ventana V22, verificación en dos pasos. */
public class Verificacion2faController {

    @FXML private Label lblCodigo;
    @FXML private Label lblError;
    @FXML private TextField txtCodigo;

    private boolean verificado = false;

    @FXML
    private void onAyuda(ActionEvent event) {
        Ayuda.mostrar("Ayuda", "Escribe el código de 6 cifras de tu aplicación de autenticación y pulsa Verificar.");
    }

    @FXML
    private void onAcercaDe(ActionEvent event) {
        Ayuda.mostrar("Acerca de", "TOLOTOLOPET. Equipo: Inés, Anartz, Eneko y Asier.");
    }

    @FXML
    private void initialize() {
        lblCodigo.setLabelFor(txtCodigo);
    }

    @FXML
    private void onVerificar(ActionEvent event) {
        String codigo = txtCodigo.getText().trim();
        // PROVISIONAL: "123456" hasta conectar la verificación real.
        if (!codigo.equals("123456")) {
            lblError.setText("Código incorrecto. Revisa las 6 cifras.");
            return;
        }
        verificado = true;
        cerrar();
    }

    @FXML
    private void onCancelar(ActionEvent event) {
        cerrar();
    }

    public boolean isVerificado() {
        return verificado;
    }

    private void cerrar() {
        txtCodigo.getScene().getWindow().hide();
    }
}
