package Controller;

import Model.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.io.*;

import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import java.awt.*;

public class DefineCourse implements Initializable{

    ReedFile reedFile=new ReedFile();
    @FXML
    private Button addBTN;

    @FXML
    private TextField codeField;

    @FXML
    private TextField nameField;

    @FXML
    private Text text;
    @FXML
    private ChoiceBox<String> choiceBox;
    private String[]courseType = {"Optional","General","Specialized"};

    private String SelectType=" ";

    public void defineCourse(ActionEvent actionEvent) {
        text.setTextAlignment(TextAlignment.CENTER);

        if (codeField.getText().equals("") || nameField.getText().equals("") || SelectType.equals(" ")) {

            text.setText("All fields must be filled");

        }
        else if (codeField.getText().matches("[0-9]+") && codeField.getText().length() == 4) {

            if (isUniqueCourseCode(codeField.getText())) {
                text.setText("This Course code is already exist!");
            } else {
                try {
                    String str = nameField.getText() + " " + codeField.getText() + " " + SelectType + "  " + "\n";
                    if (SelectType.equals("Optional")) {
                        ReedFile.courseArrayList.add(new Optional((codeField.getText()), nameField.getText()));
                        BufferedWriter writer = new BufferedWriter(new FileWriter("E:\\finalproject\\src\\courses.txt", true));
                        writer.append(str);
                        writer.close();
                        text.setText("Optional Course added Successfully");
                    } else if (SelectType.equals("Specialized")) {
                        ReedFile.courseArrayList.add(new Specialized((codeField.getText()), nameField.getText()));
                        BufferedWriter writer = new BufferedWriter(new FileWriter("E:\\finalproject\\src\\courses.txt", true));
                        writer.append(str);
                        writer.close();
                        text.setText("Specialized Course added Successfully");
                    } else if (SelectType.equals("General")) {
                        ReedFile.courseArrayList.add(new General((codeField.getText()), nameField.getText()));
                        BufferedWriter writer = new BufferedWriter(new FileWriter("E:\\finalproject\\src\\courses.txt", true));
                        writer.append(str);
                        writer.close();
                        text.setText("General Course added Successfully");
                    }
                    codeField.setText("");
                    nameField.setText("");
                    SelectType = " ";
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        else {
            text.setText("Course Code must be 4 digits");
        }
    }

    public boolean isUniqueCourseCode(String code) {
        for (Course course:ReedFile.courseArrayList) {
            if (course.getCourseCode().equals(code) ){
                return true ;
            }
        }
        return false;
    }

    public void back(ActionEvent actionEvent) {
        try {
            Stage stage = (Stage) addBTN.getScene().getWindow();
            stage.close();
            Stage primaryStage = new Stage();
            AnchorPane root = FXMLLoader.load(LoginPageController.class.getResource("/View/AdminPage.fxml"));
            primaryStage.setScene(new Scene(root));
            primaryStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        choiceBox.getItems().addAll(courseType);
        choiceBox.setOnAction(this::getCourseType);
    }
    public void getCourseType(ActionEvent event){ SelectType = choiceBox.getValue();
    }
}