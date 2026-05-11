package Controller;

import Model.Person;
import Model.ReedFile;
import Model.Student;
import Model.Teacher;
import javafx.application.Application;
import javafx.collections.transformation.TransformationList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javax.swing.*;
import java.io.IOException;
import java.net.URL;
import java.util.Objects;
import java.util.ResourceBundle;

public class LoginPageController {
    @FXML
    private TextField userField;

    @FXML
    private Button loginBTN;

    @FXML
    private PasswordField passField;

    @FXML
    private Button closeBTN;

    @FXML
    private Text text;
    public static Student loggedInStu;
    public static Teacher loggedInTeacher;

    @FXML

    public void login(javafx.event.ActionEvent actionEvent) {
        text.setTextAlignment(TextAlignment.CENTER);
        String uName = "admin";
        String pass = "1234";
        if(userField.getText().equals(uName) && passField.getText().equals(pass)){
            try {
                Stage stage = (Stage) loginBTN.getScene().getWindow();
                stage.close();
                Stage primaryStage = new Stage();
                AnchorPane root = FXMLLoader.load(LoginPageController.class.getResource("/View/AdminPage.fxml"));
                primaryStage.setScene(new Scene(root));
                primaryStage.show();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        else if (isValidStudent(userField.getText(),passField.getText())) {

            ReedFile.studentLogin = isInStudent(userField.getText(),passField.getText());
            try {
                Stage stage = (Stage) loginBTN.getScene().getWindow();
                stage.close();
                Stage primaryStage = new Stage();
                AnchorPane root = FXMLLoader.load(LoginPageController.class.getResource("/View/StudentPage.fxml"));
                primaryStage.setTitle("student");
                primaryStage.setScene(new Scene(root));
                primaryStage.show();

            } catch (IOException e) {
                e.printStackTrace();
            }
        } else if (isValidTeacher(userField.getText(),passField.getText())) {

            ReedFile.teacherLogin = isInTeacher(userField.getText(),passField.getText());
            try {
                Stage stage = (Stage) loginBTN.getScene().getWindow();
                stage.close();
                Stage primaryStage = new Stage();
                AnchorPane root = FXMLLoader.load(LoginPageController.class.getResource("/View/TeacherPage.fxml"));
                primaryStage.setTitle("teacher");
                primaryStage.setScene(new Scene(root));
                primaryStage.show();

            } catch (IOException e) {
                e.printStackTrace();
            }

        }
        else {
            text.setText("Your password or your username is not correct");
        }

    }
    private boolean isValidTeacher(String username, String password) {
        for (Teacher teacher:ReedFile.teacherArrayList) {
            if (teacher.getTeacherCode().equals(username) && teacher.getNationalCode().equals(password)){
                return true;
            }
        }
        return false;
    }

    private Teacher isInTeacher(String username, String password) {
        for (Teacher teacher:ReedFile.teacherArrayList) {
            if (teacher.getTeacherCode().equals(username) && teacher.getNationalCode().equals(password)){
                loggedInTeacher = teacher;
                return teacher;
            }
        }
        return null;
    }

    private boolean isValidStudent(String username, String password) {

        for (Student student:ReedFile.studentArrayList) {
            if (student.getStudentNumber().equals(username) && student.getNationalCode().equals(password)){
                return true;
            }
        }
        return false;
    }

    private Student isInStudent(String username, String password) {

        for (Student student:ReedFile.studentArrayList) {
            if (student.getStudentNumber().equals(username) && student.getNationalCode().equals(password)){
                loggedInStu = student;
                return student;
            }
        }
        return null;
    }

    public Student getLoggedInStu() {
        return loggedInStu;
    }

    public void setLoggedInStu(Student loggedInStu) {
        this.loggedInStu = loggedInStu;
    }

    public Teacher getLoggedInTeacher() {
        return loggedInTeacher;
    }

    public void setLoggedInTeacher(Teacher loggedInTeacher) {
        this.loggedInTeacher = loggedInTeacher;
    }
}