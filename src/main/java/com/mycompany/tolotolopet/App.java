package com.mycompany.tolotolopet;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.io.IOException;
import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class App extends Application {

    private static EntityManagerFactory emf;

    public static EntityManagerFactory getEmf() {
        return emf;
    }

    @Override
    public void start(Stage stage) throws IOException {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("proyectPU");
        URL vista = App.class.getResource("/vistas/login.fxml");
        if (vista == null) {
            throw new IOException("No se encuentra /vistas/login.fxml");
        }
        Parent raiz = new FXMLLoader(vista).load();
        stage.setScene(new Scene(raiz, 900, 700));
        stage.setTitle("TOLOTOLOPET");
        URL logoUrl = App.class.getResource("/img/LogoToloToloPet.png");
        if (logoUrl != null) {
            stage.getIcons().add(new Image(logoUrl.toExternalForm()));
        }
        stage.show();
    }
 

    @Override
    public void stop() {
        if (emf != null) {
            emf.close();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
