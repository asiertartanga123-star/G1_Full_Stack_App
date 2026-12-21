package controladores;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;

/** Diálogos de ayuda comunes a todas las ventanas. */
public final class Ayuda {

    private Ayuda() {
    }

    public static void mostrar(String titulo, String texto) {
        ButtonType aceptar = new ButtonType("_Aceptar", ButtonData.OK_DONE);
        Alert alerta = new Alert(Alert.AlertType.INFORMATION, texto, aceptar);
        alerta.setTitle(titulo);
        alerta.setHeaderText(titulo);
        alerta.showAndWait();
    }
}
