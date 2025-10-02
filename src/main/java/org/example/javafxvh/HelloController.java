package org.example.javafxvh;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController {

    @FXML
    private Button btSearch;

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnEdit;

    @FXML
    private Label labelCount;

    @FXML
    private VBox scenePane;

    @FXML
    private TableView<?> tableAdressBook;

    @FXML
    private TextField txtSearch;


    @FXML
    void new_Alert(ActionEvent event){

        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Видалення");

        alert.setHeaderText("Results");
        alert.setContentText("Видалення може призвести до зміни порядку осіб у адресній книзі");

        alert.showAndWait();
    }

    @FXML
    void opeWindow(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/org/example/javafxvh/edit.fxml"));
            Scene scene = new Scene(root, 600, 170);

            Stage stage = new Stage();
            stage.setTitle("Вікно редагування");
            stage.setResizable(false);
            stage.setScene(scene);

            if (event != null && event.getSource() instanceof Node) {
                Stage owner = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.initOwner(owner);
                stage.initModality(Modality.APPLICATION_MODAL);
            }

            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
