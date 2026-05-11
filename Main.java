import Model.ReedFile;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    public static void main(String[] args) {launch(args);}

    @Override
    public void start(Stage primaryStage) throws Exception {
        try {

            ReedFile reedFile =new ReedFile();
            reedFile.readSectionFromFile();
            reedFile.readCourseFromFile();
            reedFile.readTeacherFromFile();
            reedFile.readStudentFromFile();
            reedFile.readPresentedCourseFromFile();
            //reedFile.readStudentUnitSelectionFromFile();
            FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("View/LoginPage.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            primaryStage.setScene(scene);
            primaryStage.show();
        }
        catch (IOException e) {
            e.printStackTrace();
        }

    }
}