package  org.example.labka;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EditController {

    @FXML
    private Button cancelbutton;

    @FXML
    private TextField firsttextfield;

    @FXML
    private Label namelabel;

    @FXML
    private Label numberlabel;

    @FXML
    private Button okbutton;

    @FXML
    private TextField secondtextfiled;

    private boolean okClicked = false;
    private Person person;

    public Person getPerson() {
        return person;
    }
    public void setPerson(Person person) {
        this.person = person;
        firsttextfield.setText(person.getPip());
        secondtextfiled.setText(person.getPhone());

    }
    @FXML
    void actionSave(ActionEvent event) {
        person.setPip(firsttextfield.getText());
        person.setPhone(secondtextfiled.getText());
        okClicked = true;
        actionClose(event);
    }
    @FXML
    void actionClose(ActionEvent event) {
        Node source = (Node) event.getSource();
        Stage stage = (Stage) source.getScene().getWindow();
        stage.hide();
    }


    public boolean OkClicked() {
        return false;
    }
}
