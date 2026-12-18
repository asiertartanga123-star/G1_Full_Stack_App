package com.mycompany.tolotolopet;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class App extends Application {

    private EntityManagerFactory emf;

    @Override
    public void start(Stage stage) {
        emf = Persistence.createEntityManagerFactory("proyectPU");

        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.getTransaction().commit();
        } finally {
            em.close();
        }

        Label label = new Label("¡Conectado a MySQL con Hibernate!");
        StackPane root = new StackPane(label);
        Scene scene = new Scene(root, 640, 480);

        stage.setTitle("TOLOTOLOPET");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}