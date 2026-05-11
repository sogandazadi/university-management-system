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
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldListCell;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class TeacherList implements Initializable {
    @FXML
    private TableView<Teacher> tableview;


    @FXML
    private TableColumn<Teacher, String> nameCol;

    @FXML
    private TableColumn<Teacher, String> lastnameCol;

    @FXML
    private TableColumn<Teacher, String> nationalCode;

    @FXML
    private TableColumn<Teacher, String> teacherCode;

    @FXML
    private Button back;

    @FXML
    private Button edit;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tableview.setEditable(true);
        ObservableList<Teacher> observableList = FXCollections.observableArrayList(ReedFile.teacherArrayList);
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setCellFactory(TextFieldTableCell.forTableColumn());
        nameCol.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Teacher, String>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Teacher, String> event) {
                Teacher teacher=event.getRowValue();
                teacher.setName(event.getNewValue());
            }
        });
        lastnameCol.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        lastnameCol.setCellFactory(TextFieldTableCell.forTableColumn());
        lastnameCol.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Teacher, String>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Teacher, String> event) {
                Teacher teacher=event.getRowValue();
                teacher.setLastName(event.getNewValue());
            }
        });
        nationalCode.setCellValueFactory(new PropertyValueFactory<>("nationalCode"));
        nationalCode.setCellFactory(TextFieldTableCell.forTableColumn());
        nationalCode.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Teacher, String>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Teacher, String> event) {
                Teacher teacher=event.getRowValue();
                teacher.setNationalCode(event.getNewValue());
            }
        });
        teacherCode.setCellValueFactory(new PropertyValueFactory<>("teacherCode"));
        teacherCode.setCellFactory(TextFieldTableCell.forTableColumn());
        teacherCode.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Teacher, String>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Teacher, String> event) {
                Teacher teacher=event.getRowValue();
                teacher.setTeacherCode(event.getNewValue());
            }
        });
        tableview.setItems(observableList);



    }


    public void back(ActionEvent actionEvent) {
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

    public void edit(ActionEvent actionEvent) {


    }
}