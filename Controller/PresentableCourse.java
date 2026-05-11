package Controller;

import Model.*;
import Model.PresentedCourse;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import Model.ReedFile;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
public class PresentableCourse implements Initializable {
    @FXML
    private TableView<Course> selectCourse;

    @FXML
    private javafx.scene.control.TableColumn<Course, String> courseCode;

    @FXML
    private javafx.scene.control.TableColumn<Course, String> courseName;

    @FXML
    private javafx.scene.control.TableColumn<Course, String> courseType;

    @FXML
    private Button back;

    @FXML
    private Button selectBTN;

    @FXML
    private TableView<Section> selectSection;

    @FXML
    private javafx.scene.control.TableColumn<Section, Days> sectionsDay;

    @FXML
    private javafx.scene.control.TableColumn<Section, String> sectionsTime;

    @FXML
    private TextField capacity;

    @FXML
    private Button addBTN;

    @FXML
    private Text text;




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

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ObservableList<Course> observableList = FXCollections.observableArrayList(ReedFile.courseArrayList);
        courseCode.setCellValueFactory(new PropertyValueFactory<>("courseCode"));
        courseName.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        courseType.setCellValueFactory(new PropertyValueFactory<>("type"));
        selectCourse.setItems(observableList);


        ObservableList<Section> observableList1 = FXCollections.observableArrayList(ReedFile.sectionArrayList);
        sectionsDay.setCellValueFactory(new PropertyValueFactory<>("days"));
        sectionsTime.setCellValueFactory(new PropertyValueFactory<>("time"));
        selectSection.setItems(observableList1);


    }
    public void addCourse(ActionEvent actionEvent) {
        text.setTextAlignment(TextAlignment.CENTER);
        if (selectSection.getSelectionModel().getSelectedItem() == null || selectCourse.getSelectionModel().getSelectedItem() == null || capacity.getText().equals(""))
        {
            text.setText("All fields must be filled");
        }
        else {
            if (Integer.parseInt(capacity.getText())>=10 && Integer.parseInt(capacity.getText())<=40 ) {
                    try
                    {

                    String str = selectSection.getSelectionModel().getSelectedItem() + " " + selectCourse.getSelectionModel().getSelectedItem() + " " + LoginPageController.loggedInTeacher + " " + capacity.getText() + "\n";
                    ReedFile.presentedCourseArray.add(new PresentedCourse(selectSection.getSelectionModel().getSelectedItem(), selectCourse.getSelectionModel().getSelectedItem(), LoginPageController.loggedInTeacher, capacity.getText()));
                    BufferedWriter writer = new BufferedWriter(new FileWriter("E:\\finalproject\\src\\presentedCourse.txt", true));
                    writer.append(str);
                    writer.close();
                    text.setText("Course Added Successfully");

                    }
                    catch (IOException e) {throw new RuntimeException(e);}

            }


            else
            {
                text.setText("Capacity must be between 10 and 40");
            }
        }

    }

}