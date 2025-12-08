package org.example.labka;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class LabController {


    @FXML
    private CheckBox ChBDruz;

    @FXML
    private CheckBox ChBGnuch;

    @FXML
    private CheckBox ChBPogod;

    @FXML
    private CheckBox ChBSklad;

    @FXML
    private Label lblTrueAnswer;


    @FXML
    private ChoiceBox choiceB;

    @FXML
    private Label lblAnwerChoice;

    @FXML
    private ComboBox comboBox;
    @FXML
    private Label lblAnwerCombo;


    @FXML
    private RadioButton radioLay;
    @FXML
    private RadioButton radioCode;
    @FXML
    private RadioButton radioHier;
    @FXML
    private RadioButton radioProp;
    @FXML
    private Label lblRadio;
    private ToggleGroup radiotoggleGroup;



    public void initialize(){

        lblTrueAnswer.setText("");


        choiceB.getItems().addAll("Правильно","Неправильно");

        lblAnwerCombo.setText("");
        comboBox.getItems().addAll("BorderPane", "AncorePane","VBox", "HBox");


        lblRadio.setText("");
        radiotoggleGroup = new ToggleGroup();
        this.radioProp.setToggleGroup(radiotoggleGroup);
        this.radioLay.setToggleGroup(radiotoggleGroup);
        this.radioHier.setToggleGroup(radiotoggleGroup);
        this.radioCode.setToggleGroup(radiotoggleGroup);
    }

    @FXML
    void comboBoxPressed(ActionEvent event) {
        lblAnwerCombo.setText("Відповідь: "+comboBox.getValue().toString());
    }


    @FXML
    void checkBoxAnswer(ActionEvent event) {

        String answer = "Ваша відповідь:";

        if (ChBPogod.isSelected())
            answer += "\nпогодженість";
        if (ChBGnuch.isSelected())
            answer += "\nгнучкість";
        if (ChBDruz.isSelected())
            answer += "\nдружність";
        if (ChBSklad.isSelected())
            answer += "\nскладність";

        this.lblTrueAnswer.setText(answer);
    }

    @FXML
    void choiceBoxAnswer(ActionEvent event) {
        if (choiceB.getValue() != null) {
            lblAnwerChoice.setText("Відповідь: " + choiceB.getValue().toString());
        } else {
            lblAnwerChoice.setText("Оберіть значення");
        }
    }

    @FXML
    void RadioAnswer(ActionEvent event) {
        if (this.radiotoggleGroup.getSelectedToggle().equals(this.radioCode))
            lblRadio.setText("Відповідь: Code");
        if (this.radiotoggleGroup.getSelectedToggle().equals(this.radioHier))
            lblRadio.setText("Відповідь: Hierarchy");
        if (this.radiotoggleGroup.getSelectedToggle().equals(this.radioLay))
            lblRadio.setText("Відповідь: Layout");
        if (this.radiotoggleGroup.getSelectedToggle().equals(this.radioProp))
            lblRadio.setText("Відповідь: Properties");

    }

}