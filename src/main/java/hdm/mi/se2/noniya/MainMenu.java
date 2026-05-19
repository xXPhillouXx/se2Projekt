package hdm.mi.se2.noniya;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class MainMenu {

    @FXML private Label lblClock;
    @FXML private Label lblSubtitle;
    @FXML private Button btnLessons;
    @FXML private Button btnErrors;
    @FXML private CheckMenuItem itemSound;

    private Stage primaryStage;
    private String username;

    public Scene getMainMenuScene(Stage primaryStage, String username) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/MainMenu.fxml"));
            Parent root = loader.load();
            MainMenu controller = loader.getController();
            controller.initData(primaryStage, username);
            return new Scene(root, 800, 600);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void initData(Stage stage, String user) {
        this.primaryStage = stage;
        this.username = user;

        lblClock.setStyle("-fx-font-size: 14px; -fx-text-fill: #888888; -fx-font-family: 'Verdana';");
        lblSubtitle.setText("Welcome, " + username);
        lblSubtitle.setStyle("-fx-font-size: 16px; -fx-text-fill: #555555;");

        btnErrors.setText("Repeat Mistakes (" + UserSession.errorList.size() + ")");
        btnErrors.setStyle("-fx-padding: 8 15; -fx-font-size: 12; -fx-cursor: hand; -fx-background-color: #f8d7da;");
        // Deaktivieren, solange keine Fehler vorhanden sind
        if (UserSession.errorList.isEmpty()) btnErrors.setDisable(true);

        // Duration.ZERO: sofortiger erster Tick, kein leeres Label beim Start
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("hh:mm:ss a");
        Timeline clock = new Timeline(new KeyFrame(Duration.ZERO, e -> {
            lblClock.setText(LocalTime.now().format(dtf));
        }), new KeyFrame(Duration.seconds(1)));
        clock.setCycleCount(Timeline.INDEFINITE);
        clock.play();

        if (UserSession.isSoundOn) {
            itemSound.setSelected(true);
            itemSound.setText("Sound on");
        } else {
            itemSound.setSelected(false);
            itemSound.setText("Sound off");
        }
    }

    @FXML
    private void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/StartScreen.fxml"));
            Parent root = loader.load();
            StartScreen controller = loader.getController();
            controller.setStage(primaryStage);
            primaryStage.setScene(new Scene(root, 800, 600));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    @FXML
    private void handleSoundToggle() {
        if (itemSound.isSelected()) {
            itemSound.setText("Sound on");
            UserSession.isSoundOn = true;
        } else {
            itemSound.setText("Sound off");
            UserSession.isSoundOn = false;
        }
    }

    @FXML
    private void handleLessons() {
        Lessons lessons = new Lessons();
        primaryStage.setScene(lessons.getLessonsScene(primaryStage, username, false));
    }

    @FXML
    private void handleLessonSelect() {
        primaryStage.setScene(LessonSelectController.getLessonSelectScene(primaryStage, username));
    }

    @FXML
    private void handleErrors() {
        Lessons lessons = new Lessons();
        primaryStage.setScene(lessons.getLessonsScene(primaryStage, username, true));
    }

    @FXML
    private void handleCard() {
        primaryStage.setScene(CardManagerController.getCardManagerScene(primaryStage));
    }
}
