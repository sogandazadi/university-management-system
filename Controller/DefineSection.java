package Controller;

import Model.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import javafx.scene.text.Text;
import java.net.URL;
import java.util.ResourceBundle;

public class DefineSection implements Initializable{
    ReedFile reedFile=new ReedFile();
    @FXML
    private Button addBTN;

    @FXML
    private ChoiceBox<String> checkTime;

    @FXML
    private ChoiceBox<String> checkDay;

    @FXML
    private Text text;

    private String[]days = {"Saturday","Sunday","Monday","Tuesday","Wednesday"};
    private String SelectDay="";

    private String[]times = {"8-10","10-12","12-14","14-16","16-18","18-20"};
    private String SelectTime="";

    public void defineSection(ActionEvent actionEvent) {
        text.setTextAlignment(TextAlignment.CENTER);

        if (SelectTime.equals("") || SelectDay.equals("")) {text.setText("All fields must be filled");}

        else {
            Days d=null;
            switch (SelectDay) {
                case "Saturday" :
                    d= Days.Saturday;
                    break;
                case "Monday" :
                    d= Days.Monday;
                    break;
                case "Tuesday" :
                    d= Days.Tuesday;
                    break;
                case "Wednesday" :
                    d= Days.Wednesday;
                    break;
                case "Sunday" :
                    d=Days.Sunday;
                    break;
            };

            Section section = new Section(d,SelectTime);

            if (isUniqueSection(section))
            {
                text.setText("This section is already exist");

            }
            else
            {
                reedFile.sectionArrayList.add(section);

                try {
                    BufferedWriter writer = new BufferedWriter(new FileWriter("E:\\finalproject\\src\\sections.txt", true));
                    writer.append(String.valueOf(d)).append(" ").append(SelectTime).append("\n");
                    writer.close();

                }
                catch (Exception e){
                    e.printStackTrace();
                }

                text.setText("Section added successfully");

            }

        }

    }
    private boolean isUniqueSection(Section section) {

        for (Section section1:reedFile.sectionArrayList) {

            if (section1.getDays().equals(section.getDays()) && section1.getTime().equals(section.getTime()))
            {
                return true;
            }
        }

        return false;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        checkTime.getItems().addAll(times);
        checkTime.setOnAction(this::getTime);

        checkDay.getItems().addAll(days);
        checkDay.setOnAction(this::getDay);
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
    public void getTime(ActionEvent event){SelectTime = checkTime.getValue();}
    public void getDay(ActionEvent event){SelectDay = checkDay.getValue();}
}