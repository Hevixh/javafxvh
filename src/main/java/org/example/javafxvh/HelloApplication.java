package org.example.javafxvh;

import javafx.fxml.FXML;
import javafx.scene.control.Button;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 600, 550);
        stage.setTitle("Адресна книга");
        stage.setScene(scene);
        stage.show();
    }
}
