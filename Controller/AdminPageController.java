package Controller;
import Model.ReedFile;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class AdminPageController {
    @FXML
    private Button addTeacher;

    @FXML
    private Button addStudent;

    @FXML
    private Button defineCourse;

    @FXML
    private Button teacherList;

    @FXML
    private Button defineSection;

    @FXML
    private Button BTN;

    @FXML
    private Button studentLIst;

    public void addTeacher(ActionEvent actionEvent) {
            try {
                Stage stage = (Stage) addTeacher.getScene().getWindow();
                stage.close();
                Stage primaryStage = new Stage();
                AnchorPane root = FXMLLoader.load(LoginPageController.class.getResource("/View/TeacherRegister.fxml"));
                primaryStage.setScene(new Scene(root));
                primaryStage.show();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    public void addStudent(ActionEvent actionEvent) {
        try {
            Stage stage = (Stage) addStudent.getScene().getWindow();
            stage.close();
            Stage primaryStage = new Stage();
            AnchorPane root = FXMLLoader.load(LoginPageController.class.getResource("/View/StudentRegister.fxml"));
            primaryStage.setScene(new Scene(root));
            primaryStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void defineCourse(ActionEvent actionEvent) {
        try {
            Stage stage = (Stage) defineCourse.getScene().getWindow();
            stage.close();
            Stage primaryStage = new Stage();
            AnchorPane root = FXMLLoader.load(LoginPageController.class.getResource("/View/DefineCourse.fxml"));
            primaryStage.setScene(new Scene(root));
            primaryStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void teacherList(ActionEvent actionEvent) {
        try {
            Stage stage = (Stage) teacherList.getScene().getWindow();
            stage.close();
            Stage primaryStage = new Stage();
            AnchorPane root = FXMLLoader.load(LoginPageController.class.getResource("/View/TeacherList.fxml"));
            primaryStage.setScene(new Scene(root));
            primaryStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void defineSection(ActionEvent actionEvent) {
        try {
            Stage stage = (Stage) defineSection.getScene().getWindow();
            stage.close();
            Stage primaryStage = new Stage();
            AnchorPane root = FXMLLoader.load(LoginPageController.class.getResource("/View/DefineSection.fxml"));
            primaryStage.setScene(new Scene(root));
            primaryStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void studentList(ActionEvent actionEvent) {
        try {
            Stage stage = (Stage) studentLIst.getScene().getWindow();
            stage.close();
            Stage primaryStage = new Stage();
            AnchorPane root = FXMLLoader.load(LoginPageController.class.getResource("/View/StudentList.fxml"));
            primaryStage.setScene(new Scene(root));
            primaryStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void back(ActionEvent actionEvent) {
        try {
            Stage stage = (Stage) BTN.getScene().getWindow();
            stage.close();
            Stage primaryStage = new Stage();
            AnchorPane root = FXMLLoader.load(LoginPageController.class.getResource("/View/LoginPage.fxml"));
            primaryStage.setScene(new Scene(root));
            primaryStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
