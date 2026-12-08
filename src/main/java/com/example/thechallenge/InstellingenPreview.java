package com.example.thechallenge;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class InstellingenPreview extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("Setting_folder/settings.fxml"));
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Preview Instellingen");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}