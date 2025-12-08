package org.example.labka;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 600);

        HelloController mainController = fxmlLoader.getController();
        mainController.setNewStage(stage);


        scene.getStylesheets().add("org/example/labka/my.css");
        stage.setScene(scene);

        stage.setMinWidth(600);
        stage.setMinHeight(600);
        stage.setTitle("Адресна книга");
        stage.setScene(scene);
        stage.show();
    }


    public static void main(String[] args) {
        launch();
    }

}