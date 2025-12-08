package org.example.labka;

import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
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
    private TableColumn<Person, String> nametablecolumb;

    @FXML
    private TableColumn<Person, String> numbertablecolumb;

    @FXML
    private Label label;

    @FXML
    private TableView<Person> tableAddressBook;

    @FXML
    private TextField txtSearch;

    @FXML
    private Button btnOth;

    @FXML
    private Button otherlabs;

    @FXML
    private Button butlab6;



    private Stage newStage;
    private Stage editDialogStage;
    private Parent root;
    private FXMLLoader fxmlLoaders = new FXMLLoader();
    CollectionAddressBook collectionAddressBook = new CollectionAddressBook();


    private void showEditDialog(Person person) {

        EditController editController = fxmlLoaders.getController();


        if (editDialogStage == null) {
            editDialogStage = new Stage();
            editDialogStage.setScene(new Scene(root));
            editDialogStage.setTitle("Вікно редагування");
            editDialogStage.setResizable(false);
            editDialogStage.initModality(Modality.WINDOW_MODAL);
            editDialogStage.initOwner(newStage);
        }

        editController.setPerson(person);

        editDialogStage.showAndWait();

        // return editController.OkClicked();
    }

    @FXML
    void openWindow(ActionEvent event) {
        Button clickedButton = (Button) event.getSource();
        Person selectedPerson = tableAddressBook.getSelectionModel().getSelectedItem();

        switch (clickedButton.getId()) {
            case "btnAdd":
                Person newPerson = new Person();
                showEditDialog(newPerson);
                collectionAddressBook.add(newPerson);
                break;

            case "btnEdit":
                if (selectedPerson != null) {
                    // if (showEditDialog(selectedPerson)) {
                    showEditDialog(selectedPerson);
                    collectionAddressBook.update(selectedPerson);
                    //  }
                } else {
                    new Alert(Alert.AlertType.WARNING, "Будь ласка, виберіть запис для редагування.").showAndWait();
                }
                break;

            case "btnDelete":
                if (selectedPerson != null) {
                    information_Alert(event);
                } else {
                    new Alert(Alert.AlertType.WARNING, "Будь ласка, виберіть запис для видалення.").showAndWait();
                }
                break;
        }
    }


    @FXML
    void showDialog() {
        if (editDialogStage == null) {
            editDialogStage = new Stage();
            editDialogStage.setScene(new Scene(root));
            editDialogStage.setTitle("Вікно редагування");
            editDialogStage.setResizable(false);
            editDialogStage.initModality(Modality.WINDOW_MODAL);
            editDialogStage.initOwner(newStage);
        }
        editDialogStage.showAndWait();
    }


    @FXML
    void old_openWindow_legacy(ActionEvent event) throws IOException {
        Button clickedButton = (Button) event.getSource();
        switch (clickedButton.getId()) {
            case "btnAdd":
                // ВИКЛИК: showDialog();
                break;
            case "btnEdit":
                // ВИКЛИК: showDialog();
                break;
            case "btnDelete":
                break;
        }
    }


    @FXML
    void old_showDialog_legacy(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("second.fxml"));
        try {
            Stage stage = new Stage();
            Scene scene = new Scene(fxmlLoader.load());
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
    void old_show_legacy(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("second.fxml"));
        try {
            Stage stage = new Stage();
            Scene scene = new Scene(fxmlLoader.load(), 600, 600);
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


    @FXML
    void old_new_Alert_legacy(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Видалення");
        alert.setHeaderText("Results:");
        alert.setContentText("Ви успішно видалили запис! ");
        alert.showAndWait();
    }


    public void setNewStage(Stage newStage) {
        this.newStage = newStage;
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            fxmlLoaders.setLocation(getClass().getResource("second.fxml"));
            root = fxmlLoaders.load();
        } catch (IOException e) {
            e.printStackTrace();
        }

        nametablecolumb.setCellValueFactory(new PropertyValueFactory<>("pip"));
        numbertablecolumb.setCellValueFactory(new PropertyValueFactory<>("phone"));
        collectionAddressBook.testData();
        tableAddressBook.setItems(collectionAddressBook.getPersonList());

        label.setText("Кількість записів:" + collectionAddressBook.getPersonList().size());
        collectionAddressBook.getPersonList().addListener(new ListChangeListener<Person>() {
            @Override
            public void onChanged(Change<? extends Person> change) {
                label.setText("Кількість записів:" + collectionAddressBook.getPersonList().size());
            }
        });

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


    @FXML
    void information_Alert(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Видалення");
        alert.setContentText("Ви впевненні, що хочете видалити запис? ");

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            Person selectedPerson = tableAddressBook.getSelectionModel().getSelectedItem();
            if (selectedPerson != null) {
                collectionAddressBook.delete(selectedPerson);
                this.label.setText("Запис видалено!");
            }
        } else if (result.isPresent() && result.get() == ButtonType.CANCEL) {
            this.label.setText("Відмінено!");
        } else {
            this.label.setText("-");
        }
    }
    
    // лаб

    @FXML
    void openOtherLabs() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("sample.fxml"));
            Parent root = loader.load();


            Stage stage = new Stage();
            Scene scene = new Scene(root, 600, 600);

            stage.setTitle("Практичні");
            //stage.setResizable(false);
            stage.initModality(Modality.NONE);

            stage.initOwner(otherlabs.getScene().getWindow());
            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }


    }

    @FXML
    void openMenu(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("menu.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            Scene scene = new Scene(root, 600, 400);

            stage.setTitle("Меню");
            stage.setResizable(false);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.initOwner(butlab6.getScene().getWindow());

            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}