package Controller;

import Model.ReedFile;
import Model.Teacher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.io.*;

import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

import java.util.ArrayList;

public class TeacherRegister {
    @FXML
    private Text text;

    public void setText(Text text) {
        this.text = text;
    }

    @FXML
    private Button BTN;

    @FXML
    private TextField firstname;

    @FXML
    private TextField lastName;

    @FXML
    private TextField nationalCode;

    @FXML
    private TextField teacherCode;

    public void register(ActionEvent actionEvent) {
        text.setTextAlignment(TextAlignment.CENTER);

        if (firstname.getText().equals("") || lastName.getText().equals("") || nationalCode.getText().equals("") || teacherCode.getText().equals(""))
        {
            text.setText("All fields must be filled");

        }

        else if(teacherCode.getText().matches("[0-9]+") && teacherCode.getText().length() >= 7)

        {
            if (isUniqueTeacherNum(teacherCode.getText()))
            {

                text.setText("This teacher with this teacher number or national code is already exist!");

            }
            else

            {
                try {

                    String str = firstname.getText() + " " + lastName.getText() + " " + nationalCode.getText() + " " + teacherCode.getText() + "\n";
                    ReedFile.teacherArrayList.add(new Teacher(firstname.getText(),lastName.getText(),nationalCode.getText(),teacherCode.getText()));
                    BufferedWriter writer = new BufferedWriter(new FileWriter("E:\\finalproject\\src\\teachers.txt", true));
                    writer.append(str);
                    writer.close();
                    text.setText("Teacher added successfully");
                    firstname.setText("");
                    lastName.setText("");
                    nationalCode.setText("");
                    teacherCode.setText("");

                }
                catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }
        }

        else
        {
            text.setText("Teacher Code must be at least 7 digits");
        }
    }

    private boolean isUniqueTeacherNum(String username) {
        for (Teacher teacher:ReedFile.teacherArrayList) {
            if (teacher.getTeacherCode().equals(username) ){
                return true;
            }
        }
        return false;
    }

    public void back(javafx.event.ActionEvent actionEvent) {
        try {
            Stage stage = (Stage) BTN.getScene().getWindow();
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
