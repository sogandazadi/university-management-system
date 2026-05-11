package Controller;

import Model.ReedFile;
import Model.Student;
import Model.Teacher;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Observable;
import java.util.ResourceBundle;


public class StudentList implements Initializable {
    @FXML
    private TableView<Student> listview;

    @FXML
    private TableColumn<Student, String> nameCol;

    @FXML
    private TableColumn<Student, String> lastCol;

    @FXML
    private TableColumn<Student, String> nationalCode;

    @FXML
    private TableColumn<Student, String> StudentCode;

    @FXML
    private Button back;

    @Override
    public void initialize(URL location, ResourceBundle resources)
    {
        listview.setEditable(true);
        ObservableList<Student> observableList = FXCollections.observableArrayList(ReedFile.studentArrayList);
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setCellFactory(TextFieldTableCell.forTableColumn());
        nameCol.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Student, String>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Student, String> event) {
                Student student=event.getRowValue();
                student.setName(event.getNewValue());
            }
        });
        lastCol.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        lastCol.setCellFactory(TextFieldTableCell.forTableColumn());
        lastCol.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Student, String>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Student, String> event) {
                Student student=event.getRowValue();
                student.setLastName(event.getNewValue());
            }
        });
        nationalCode.setCellValueFactory(new PropertyValueFactory<>("nationalCode"));
        nationalCode.setCellFactory(TextFieldTableCell.forTableColumn());
        nationalCode.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Student, String>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Student, String> event) {
                Student student=event.getRowValue();
                student.setNationalCode(event.getNewValue());
            }
        });
        StudentCode.setCellValueFactory(new PropertyValueFactory<>("studentNumber"));
        StudentCode.setCellFactory(TextFieldTableCell.forTableColumn());
        StudentCode.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Student, String>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Student, String> event) {
                Student student=event.getRowValue();
                student.setStudentNumber(event.getNewValue());
            }
        });
        listview.setItems(observableList);

    }

    public void back(ActionEvent actionEvent){
        try {
        Stage stage = (Stage) back.getScene().getWindow();
        stage.close();
        Stage primaryStage = new Stage();
        AnchorPane root = FXMLLoader.load(LoginPageController.class.getResource("/View/AdminPage.fxml"));
        primaryStage.setScene(new Scene(root));
        primaryStage.show();

    } catch (IOException e) {
        e.printStackTrace();
    }
   }

}

