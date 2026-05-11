package Controller;

import Model.ReedFile;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.fxml.Initializable;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.text.Text;
import java.net.URL;
import java.util.ResourceBundle;

import Model.SelectUnit;

public class StudentGrades implements Initializable {
    @FXML
    private TableView<SelectUnit> selectedCourses;
    @FXML
    private  javafx.scene.control.TableColumn<SelectUnit, PresentedCourse> courseCol;
    @FXML
    private TableColumn<SelectUnit, String> GradeCol;

    @FXML
    private javafx.scene.control.TableColumn<SelectUnit,Integer> rankCol;

    @FXML
    private Button back;

    @FXML
    private Text textAverage;

    @FXML
    private TextField averageText;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ObservableList<SelectUnit> observableList = FXCollections.observableArrayList(ReedFile.studentSelectUnit);
        courseCol.setCellValueFactory(new PropertyValueFactory<>("presentedCourse"));
        GradeCol.setCellValueFactory(new PropertyValueFactory<SelectUnit, String>("grade"));
        rankCol.setCellValueFactory(new PropertyValueFactory<>("rank"));
        selectedCourses.setItems(observableList);

    }

    public void back(ActionEvent actionEvent){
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
