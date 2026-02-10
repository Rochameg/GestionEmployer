package com.example.javafxhibernate;


import com.example.javafxhibernate.util.HibernateUtil;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/main.fxml"));
            Parent root = loader.load();


            Scene scene = new Scene(root, 800, 600);


            primaryStage.setTitle("Gestion Employés");
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(700);
            primaryStage.setMinHeight(500);
            primaryStage.show();

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Erreur lors du chargement de l'interface : " + e.getMessage());
        }
    }

    @Override
    public void stop() {

        HibernateUtil.shutdown();
        System.out.println("Application");
    }

    public static void main(String[] args) {
        launch(args);
    }
}