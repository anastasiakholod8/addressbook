package org.example.labka;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnEdit;

    @FXML
    private Button btnSearch;

    @FXML
    private TableColumn<?, ?> nametablecolumb;

    @FXML
    private TableColumn<?, ?> numbertablecolumb;

    @FXML
    private Label label;

    @FXML
    private TableView<?> tableAddressBook;

    @FXML
    private TextField txtSearch;

    @FXML
    private Button btnOth;




    @FXML
    void showDialog(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("second.fxml"));
        try {
            Stage stage = new Stage();
            Scene scene = new Scene(fxmlLoader.load());

           // scene.getStylesheets().add(getClass().getResource("my.css").toExternalForm());

            stage.setScene(scene);

            stage.setTitle("Редагування");
            stage.setMinHeight(100);
            stage.setMinWidth(400);
            stage.setResizable(false);
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnAdd.getScene().getWindow());
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();

        }
    }

   @FXML
   void new_Alert(ActionEvent event) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Видалення");

        alert.setHeaderText("Results:");
        alert.setContentText("Ви успішно видалили запис! ");

        alert.showAndWait();

    }
    @FXML
    void show(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("second.fxml"));
        try {
            Stage stage = new Stage();
            Scene scene = new Scene(fxmlLoader.load(), 600, 600);

           // scene.getStylesheets().add(getClass().getResource("my.css").toExternalForm());

            stage.setScene(scene);

            stage.setTitle("Редагування");
            stage.setMinHeight(600);
            stage.setMinWidth(600);
            stage.setResizable(false);
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnEdit.getScene().getWindow());
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();

        }


    }
//    @FXML
//    void new_Alert(ActionEvent event) {
//
//        Alert alert = new Alert(Alert.AlertType.WARNING);
//        alert.setTitle("Видалення");
//
//        alert.setHeaderText("Results:");
//        alert.setContentText("Видалення може призвести до зміни порядку осіб у  Адресній книзі! ");
//
//        alert.showAndWait();
//
//    }
    @FXML
    void information_Alert(ActionEvent event) {

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Видалення");

     alert.setContentText("Ви впевненні, що хочете видалити запис? ");

     if (alert.showAndWait().get() == null) {
        this.label.setText("No selection!");
    } else if (alert.showAndWait().get() == ButtonType.OK) {
        this.label.setText("Запис видалено!");
    } else if (alert.showAndWait().get() == ButtonType.CANCEL) {
        this.label.setText("Відмінено!");
    } else {
        this.label.setText("-");
    }

    }


    public void initialize(URL url, ResourceBundle resourceBundle){
        btnOth.setOnAction(actionEvent -> {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("otherlabs.fxml"));
            Stage stage = new Stage();
            Scene scene = null;
            try {
                scene = new Scene(fxmlLoader.load(), 600, 600);
            } catch (IOException e) {
                e.printStackTrace();
            }
            stage.setTitle("Інші практичні");
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        });
    }
}


