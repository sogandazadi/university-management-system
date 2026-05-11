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

public class TeachersStudentList implements Initializable {
    @FXML
    private TableView<Student> TeachersStudentList;

    @FXML
    private TableColumn<?, ?> nameCol;

    @FXML
    private TableColumn<Student, String> lastNameCol;

    @FXML
    private TableColumn<Student, String> nationalCodeCol;

    @FXML
    private TableColumn<Student, String> studentCodeCol;

    @FXML
    private TableColumn<Student, String> gradeCol;

    @FXML
    private Button back;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        TeachersStudentList.setEditable(true);
        ObservableList<Student> observableList = FXCollections.observableArrayList(ReedFile.studentArrayList);
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        lastNameCol.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        nationalCodeCol.setCellValueFactory(new PropertyValueFactory<>("nationalCode"));
        studentCodeCol.setCellValueFactory(new PropertyValueFactory<>("studentNumber"));
        gradeCol.setCellValueFactory(new PropertyValueFactory<>("grade"));
        gradeCol.setCellFactory(TextFieldTableCell.forTableColumn());
        gradeCol.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Student, String>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Student, String> event) {
                Student student=event.getRowValue();
                student.setGrade(event.getNewValue());
            }
        });
        TeachersStudentList.setItems(observableList);
    }

    public void back(ActionEvent actionEvent) {
        try {
            Stage stage = (Stage) back.getScene().getWindow();
            stage.close();
            Stage primaryStage = new Stage();
            AnchorPane root = FXMLLoader.load(LoginPageController.class.getResource("/View/TeacherPage.fxml"));
            primaryStage.setScene(new Scene(root));
            primaryStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
