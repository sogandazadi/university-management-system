package Controller;

import Model.Student;
import javafx.fxml.Initializable;

import java.net.URL;
import java.util.ResourceBundle;
import Model.ReedFile;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import java.io.IOException;
public class WeeklyTable implements Initializable {
    @FXML
    private TableView<?> weeklyTable;

    @FXML
    private TableColumn<?, ?> courseCol;

    @FXML
    private TableColumn<?, ?> satCol;

    @FXML
    private TableColumn<?, ?> sunCol;

    @FXML
    private TableColumn<?, ?> monCol;

    @FXML
    private TableColumn<?, ?> tueCol;

    @FXML
    private TableColumn<?, ?> wedCol;

    @FXML
    private Button back;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

    public void back(ActionEvent actionEvent) {
        try {
            Stage stage = (Stage) back.getScene().getWindow();
            stage.close();
            Stage primaryStage = new Stage();
            AnchorPane root = FXMLLoader.load(LoginPageController.class.getResource("/View/StudentPage.fxml"));
            primaryStage.setScene(new Scene(root));
            primaryStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
