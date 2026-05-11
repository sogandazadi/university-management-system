package Controller;

import Model.ReedFile;
import Model.Student;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ChangePassword {
    @FXML
    private Button back;

    @FXML
    private Button changeBTN;

    @FXML
    private TextField oldPass;

    @FXML
    private TextField newPass;
    @FXML
    private Text text;
    static LoginPageController loginPageController = new LoginPageController();


    public void changePass(ActionEvent actionEvent) {
        text.setTextAlignment(TextAlignment.CENTER);

        if (oldPass.getText().equals("") || newPass.getText().equals("") )
        {
            text.setText("All fields must be filled");

        }
        else if (loginPageController.getLoggedInStu().getNationalCode().equals(oldPass.getText()))
        //(isValidOldPass(oldPass.getText()))
        {

            loginPageController.getLoggedInStu().setNationalCode(newPass.getText());
            text.setText("Changes completed successfully");

        }
        else {
            text.setText("Your old password doesnt match");
        }
    }

    public void back(ActionEvent actionEvent) {
        {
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
}
