package hdm.mi.se2.noniya;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.sql.SQLException;
import java.util.ArrayList;

public class StartScreen {

    @FXML private Button continueButton;
    @FXML private Button deleteUserButton;
    @FXML private Button renameUserButton;
    @FXML private ComboBox<String> userComboBox;
    @FXML private TextField nameField;

    private Stage primaryStage;

    public void setStage(Stage stage) {
        this.primaryStage = stage;
    }

    @FXML
    public void initialize() {
        loadUsers();

        deleteUserButton.setDisable(true);
        renameUserButton.setDisable(true);
        continueButton.setDisable(true);

        // Weiter-Button: Texteingabe oder Dropdown-Auswahl genügt
        userComboBox.valueProperty().addListener((obs, oldVal, newVal) -> {
            boolean hasSelection = newVal != null;
            deleteUserButton.setDisable(!hasSelection);
            renameUserButton.setDisable(!hasSelection);
            boolean hasNameInput = !nameField.getText().trim().isEmpty();
            continueButton.setDisable(!hasSelection && !hasNameInput);
        });

        nameField.textProperty().addListener((obs, oldVal, newVal) -> {
            boolean hasNameInput = !newVal.trim().isEmpty();
            boolean hasSelection = userComboBox.getValue() != null;
            continueButton.setDisable(!hasNameInput && !hasSelection);
        });
    }

    @FXML
    private void onContinueClick() {
        String newName = nameField.getText().trim();
        String selectedName = userComboBox.getValue();
        String currentUsername = "";

        try {
            // Texteingabe hat Vorrang vor Dropdown-Auswahl
            if (!newName.isEmpty()) {
                Database.createUser(newName);
                System.out.println("User saved: " + newName);
                currentUsername = newName;
                loadUsers();
                userComboBox.setValue(newName);
                User newUser = Database.getUser(newName);
                Main.setCurrentUser(newUser);
            } else if (selectedName != null) {
                User user = Database.getUser(selectedName);
                Main.setCurrentUser(user);
                System.out.println("User loaded: " + user.getName());
                currentUsername = user.getName();
            } else {
                System.out.println("Please enter or select a name.");
                return;
            }
        } catch (SQLException e) {
            if (e.getMessage().contains("UNIQUE")) {
                System.out.println("This name already exists!");
            } else {
                System.out.println("Error: " + e.getMessage());
            }
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/MainMenu.fxml"));
            Parent root = loader.load();
            MainMenu controller = loader.getController();
            controller.initData(primaryStage, currentUsername);
            primaryStage.setScene(new Scene(root, 800, 600));
            primaryStage.show();
        } catch (Exception e) {
            System.out.println("Error switching to main menu: " + e.getMessage());
        }
    }

    private void loadUsers() {
        userComboBox.getItems().clear();
        try {
            ArrayList<User> users = Database.getAllUsers();
            for (User u : users) {
                userComboBox.getItems().add(u.getName());
            }
        } catch (SQLException e) {
            System.out.println("Error loading users: " + e.getMessage());
        }
    }

    @FXML
    private void onDeleteUser() {
        String selectedName = userComboBox.getValue();
        if (selectedName == null) {
            System.out.println("No user selected.");
            return;
        }
        try {
            Database.deleteUser(selectedName);
            System.out.println("User deleted: " + selectedName);
            loadUsers();
            userComboBox.setValue(null);
        } catch (SQLException e) {
            System.out.println("Error deleting user: " + e.getMessage());
        }
    }

    @FXML
    private void onRenameUser() {
        String selectedName = userComboBox.getValue();
        String newName = nameField.getText().trim();
        if (selectedName == null) {
            System.out.println("No user selected.");
            return;
        }
        if (newName.isEmpty()) {
            System.out.println("Please enter a new name.");
            return;
        }
        try {
            Database.renameUser(selectedName, newName);
            System.out.println("User renamed: " + selectedName + " -> " + newName);
            loadUsers();
            userComboBox.setValue(newName);
        } catch (SQLException e) {
            if (e.getMessage().contains("UNIQUE")) {
                System.out.println("This name already exists!");
            } else {
                System.out.println("Error renaming user: " + e.getMessage());
            }
        }
    }
}
