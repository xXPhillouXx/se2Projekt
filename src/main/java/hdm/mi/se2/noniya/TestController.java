package hdm.mi.se2.noniya;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

import java.sql.SQLException;
import java.util.ArrayList;

public class TestController {

    @FXML private ChoiceBox<User> userList;
    @FXML public TextField usernameInput;

    @FXML
    private void initialize() {
        reloadUserChoices();
    }

    private void reloadUserChoices() {
        try {
            ArrayList<User> users = Database.getAllUsers();
            userList.getItems().setAll(users);
            if (!users.isEmpty()) {
                userList.setValue(users.getLast());
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    @FXML
    public void createUser(ActionEvent actionEvent) {
        try {
            Database.createUser(usernameInput.getText());
            reloadUserChoices();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    @FXML
    public void login(ActionEvent actionEvent) {
        UserSession.setUser(userList.getValue());
        System.out.println("Session user set: " + userList.getValue());
    }
}
