package hdm.mi.se2.noniya;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.ArrayList;

public class LessonSelectController {

    @FXML private Button btnSection4;
    @FXML private Button btnSection5;
    @FXML private Label lblStars;
    @FXML private Label lblSection4Lock;
    @FXML private Label lblSection5Lock;

    private Stage primaryStage;
    private String username;

    public static Scene getLessonSelectScene(Stage stage, String username) {
        try {
            FXMLLoader loader = new FXMLLoader(LessonSelectController.class.getResource("/LessonSelect.fxml"));
            Parent root = loader.load();
            LessonSelectController controller = loader.getController();
            controller.initData(stage, username);
            return new Scene(root, 800, 600);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void initData(Stage stage, String username) {
        this.primaryStage = stage;
        this.username = username;

        int stars = 0;
        try {
            User user = Database.getUser(username);
            if (user != null) stars = user.getStars();
        } catch (SQLException e) {
            System.out.println(e);
        }

        lblStars.setText("★ " + stars + " Sterne");

        btnSection4.setDisable(stars < 5);
        btnSection5.setDisable(stars < 15);
        lblSection4Lock.setVisible(stars < 5);
        lblSection5Lock.setVisible(stars < 15);
    }

    @FXML private void handleSection1() { launch(Questions.getSection1()); }
    @FXML private void handleSection2() { launch(Questions.getSection2()); }
    @FXML private void handleSection3() { launch(Questions.getSection3()); }
    @FXML private void handleSection4() { launch(Questions.getSection4()); }
    @FXML private void handleSection5() { launch(Questions.getSection5()); }

    private void launch(ArrayList<Lessons.Exercise> questions) {
        Lessons lessons = new Lessons();
        primaryStage.setScene(lessons.getLessonsSceneForTopic(primaryStage, username, questions));
    }

    @FXML
    private void handleBack() {
        MainMenu menu = new MainMenu();
        primaryStage.setScene(menu.getMainMenuScene(primaryStage, username));
    }
}
