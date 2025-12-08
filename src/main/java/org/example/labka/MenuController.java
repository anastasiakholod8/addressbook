package org.example.labka;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class MenuController implements Initializable {
    @FXML
    private RadioMenuItem first;
    @FXML
    private TextField textField;
    @FXML
    private RadioMenuItem second;

    private ToggleGroup toggleContextText;


    private Stage newStage;
    @FXML
    private AnchorPane scenePane;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        toggleContextText = new ToggleGroup();
        first.setToggleGroup(toggleContextText);
        second.setToggleGroup(toggleContextText);
    }

    @FXML
    void exitButton(ActionEvent event) {

        newStage = (Stage) scenePane.getScene().getWindow();
        System.out.println("Success");
        newStage.close();
    }

    @FXML
    void  onToggleChange(ActionEvent event) {
        if (toggleContextText.getSelectedToggle().equals(this.first))
            textField.setText("RandomText");
        else if (toggleContextText.getSelectedToggle().equals(this.second))
            textField.setText(null);
    }



}
