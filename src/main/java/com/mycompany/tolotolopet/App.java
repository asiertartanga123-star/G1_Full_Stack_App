package com.mycompany.tolotolopet;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("proyectPU");

        Label label = new Label("¡Conectado a MySQL con Hibernate!");
        Scene scene = new Scene(new StackPane(label), 640, 480);

        stage.setTitle("TOLOTOLOPET");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}