package org.example.labka;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;



public class OtherLabs {
    @FXML
    private ImageView imageView;
    @FXML
    private Button choose;
    @FXML
    private Label text;




    Image image = new Image(getClass().getResourceAsStream("forest2.jpg"));

        @FXML
        void changeLabel(ActionEvent event) {

            imageView.setImage(image);
            text.setText("Ви успішно змінити картинку!");
            choose.setDisable(true);

        }


    }



