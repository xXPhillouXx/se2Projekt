package hdm.mi.se2.noniya;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.ArrayList;

public class CardManagerController {

    ArrayList<Card> cards;
    Card currentCard;
    // getCurrentUser() darf zum Zeitpunkt der Instanziierung nicht null sein
    int userId = Main.getCurrentUser().getId();

    public TextField questionField;
    public TextField answerField;

    public TableView<Card> cardTable;
    public TableColumn<Card, String> questionColumn;
    public TableColumn<Card, String> answerColumn;

    public static Scene getCardManagerScene(Stage primaryStage) {
        try {
            FXMLLoader loader = new FXMLLoader(CardManagerController.class.getResource("/CardManager.fxml"));
            Parent root = loader.load();
            CardManagerController controller = loader.getController();
            return new Scene(root, 800, 600);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @FXML
    private void initialize() {
        cardTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> onCardSelected(newSelection));
        updateCards();
    }

    private void onCardSelected(Card selected) {
        if (selected != null) {
            currentCard = selected;
            questionField.setText(selected.getFront());
            answerField.setText(selected.getBack());
        }
    }

    public void updateCards() {
        try {
            cards = Database.getAllCardsFromUserId(userId);
            questionColumn.setCellValueFactory(cell ->
                    new javafx.beans.property.SimpleStringProperty(cell.getValue().getFront()));
            answerColumn.setCellValueFactory(cell ->
                    new javafx.beans.property.SimpleStringProperty(cell.getValue().getBack()));
            ObservableList<Card> data = FXCollections.observableArrayList(cards);
            cardTable.setItems(data);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void onStartLearning(ActionEvent event) {
        if (cards.isEmpty()) return;
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = CardController.getLearningScene(stage);
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onDeleteCard(ActionEvent actionEvent) {
        if (currentCard == null) return;
        try {
            Database.deleteCard(currentCard.getId());
            updateCards();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public void onAddCard(ActionEvent actionEvent) {
        try {
            Database.createCard(userId, questionField.getText(), answerField.getText());
            updateCards();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public void onUpdateCard(ActionEvent actionEvent) {
        try {
            Database.editCard(currentCard.getId(), questionField.getText(), answerField.getText());
            updateCards();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public void onBack(ActionEvent actionEvent) {
        // TODO: zurück zum Hauptmenü navigieren
    }
}
