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

<<<<<<< HEAD
    //@Override
    // public void start(Stage stage) throws Exception {
    //   EntityManagerFactory emf = Persistence.createEntityManagerFactory("proyectPU");
    //  FXMLLoader loader = new FXMLLoader(App.class.getResource("primary.fxml"));
    //  stage.setScene(new Scene(loader.load(), 640, 480));
    //  stage.show();
    //}
    // public static void main(String[] args) {
    //     launch();
    //}
 @Override
public void start(Stage stage) throws Exception {
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("proyectPU");
    EntityManager em = emf.createEntityManager();
    try {
        em.getTransaction().begin();
        em.getTransaction().commit();
    } finally {
        em.close();
=======
    @Override
    public void start(Stage stage) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("proyectPU");

        Label label = new Label("¡Conectado a MySQL con Hibernate!");
        Scene scene = new Scene(new StackPane(label), 640, 480);

        stage.setTitle("TOLOTOLOPET");
        stage.setScene(scene);
        stage.show();
>>>>>>> c607caaee92eca625c0949529ce3c02219c69dc7
    }

    javafx.scene.layout.StackPane root = new javafx.scene.layout.StackPane();
    stage.setScene(new Scene(root, 640, 480));
    stage.setOnCloseRequest(event -> emf.close());
    stage.show();
}
}
