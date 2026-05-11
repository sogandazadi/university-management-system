package Controller;

import Model.ReedFile;
import Model.Student;
import Model.Teacher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;

import java.io.*;

import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

import java.util.ArrayList;

public class StudentRegister {

    @FXML
    private Button BTN;

    @FXML
    private TextField firstname;
    @FXML
    private Button back;

    @FXML
    private TextField lastName;

    @FXML
    private TextField nationalCode;

    @FXML
    private TextField StudentCode;

    @FXML
    private Text text;
    public static ArrayList<Student> students=new ArrayList<>();

    public void register(ActionEvent actionEvent){
        text.setTextAlignment(TextAlignment.CENTER);
        if (firstname.getText().equals("") || lastName.getText().equals("") || nationalCode.getText().equals("") || StudentCode.getText().equals(""))
        {
            text.setText("All fields must be filled");

        }

        else if(StudentCode.getText().matches("[0-9]+") && StudentCode.getText().length() >= 7)

        {
            if (isUniqueStudentNum(StudentCode.getText()))
            {

                text.setText("This student code is already exist!");

            }
            else

            {
                try {

                    String str = firstname.getText() + " " + lastName.getText() + " " + nationalCode.getText() + " " + StudentCode.getText() + "\n";
                    ReedFile.studentArrayList.add(new Student(firstname.getText(),lastName.getText(),nationalCode.getText(),StudentCode.getText()));
                    BufferedWriter writer = new BufferedWriter(new FileWriter("E:\\finalproject\\src\\students.txt", true));
                    writer.append(str);
                    writer.close();
                    students.add(new Student());
                    text.setText("Student added successfully");
                    firstname.setText("");
                    lastName.setText("");
                    nationalCode.setText("");
                    StudentCode.setText("");

                }
                catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }
        }

        else
        {
            text.setText("Student Code must be at least 7 digits");
        }
    }
    private boolean isUniqueStudentNum(String username) {
        for (Student student:ReedFile.studentArrayList) {
            if (student.getStudentNumber().equals(username) ){
                return true;
            }
        }
        return false;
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
}



/*

 */