package Controller;

import Model.Course;
import Model.ReedFile;
import Model.Section;
import Model.Teacher;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableView;
import javafx.fxml.Initializable;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import javafx.scene.text.Text;
import java.net.URL;
import java.util.ResourceBundle;
public class PresentedCourse implements Initializable {
    @FXML
    private TableView<Model.PresentedCourse> selectCourse;

    @FXML
    private javafx.scene.control.TableColumn<PresentedCourse, String> codeCol;

    @FXML
    private javafx.scene.control.TableColumn<PresentedCourse, Course> CourseCol;

    @FXML
    private javafx.scene.control.TableColumn<PresentedCourse, Section> sectionCol;

    @FXML
    private javafx.scene.control.TableColumn<PresentedCourse, Teacher> teacherCol;

    @FXML
    private javafx.scene.control.TableColumn<PresentedCourse, String> capacityCol;

    @FXML
    private Button back;

    @FXML
    private Button selectField;

    @FXML
    private ChoiceBox<String> choiceSort;

    private String[] sortItems = {"Teacher's name", "Course's Code", "Course's Name"};

    private String SelectSortItem = "";
    @FXML
    private Text text;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ObservableList<Model.PresentedCourse> observableList = FXCollections.observableArrayList(ReedFile.presentedCourseArray);
        CourseCol.setCellValueFactory(new PropertyValueFactory<>("course"));
        sectionCol.setCellValueFactory(new PropertyValueFactory<>("section"));
        teacherCol.setCellValueFactory(new PropertyValueFactory<>("teacher"));
        capacityCol.setCellValueFactory(new PropertyValueFactory<>("Capacity"));
        selectCourse.setItems(observableList);

        choiceSort.getItems().addAll(sortItems);
        choiceSort.setOnAction(this::getSortItem);

    }

    public void getSortItem(ActionEvent actionEvent) {
        SelectSortItem = choiceSort.getValue();
    }

    public void selectCourse(ActionEvent actionEvent) {
        text.setTextAlignment(TextAlignment.CENTER);
        if (selectCourse.getSelectionModel().getSelectedItem() == null ) {
            text.setText("All fields must be filled");
        }
        else{
            try {

                String str = selectCourse.getSelectionModel().getSelectedItem() + " " + "\n";
                ReedFile.studentSelectUnit.add(new Model.SelectUnit(selectCourse.getSelectionModel().getSelectedItem()));
                BufferedWriter writer = new BufferedWriter(new FileWriter("E:\\finalproject\\src\\studentUnitSelection.txt", true));
                writer.append(str);
                writer.close();
                text.setText("Course Added Successfully");

            }
            catch (IOException e) {
                throw new RuntimeException(e);
            }

        }

    }
    public void sorting(){
        ObservableList<Model.PresentedCourse> observableList = FXCollections.observableArrayList(ReedFile.presentedCourseArray);
        if (SelectSortItem.equals("Teacher's name")){
            SortedList<Model.PresentedCourse> sortedList = new SortedList(observableList);
            selectCourse.setItems(sortedList);
        }
    }

        public void back (ActionEvent actionEvent){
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
