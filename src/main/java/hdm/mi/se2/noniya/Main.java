package hdm.mi.se2.noniya;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    // Eingeloggter Benutzer, global über Getter verfügbar
    private static User currentUser;

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        // DB-Initialisierung vor dem ersten Bildschirm
        Database.init();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/StartScreen.fxml"));
        Parent root = loader.load();

        StartScreen controller = loader.getController();
        controller.setStage(primaryStage);

        primaryStage.setScene(new Scene(root, 800, 600));
        primaryStage.show();
        primaryStage.setTitle("Noniya");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
