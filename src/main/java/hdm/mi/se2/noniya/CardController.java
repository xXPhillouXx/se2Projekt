package hdm.mi.se2.noniya;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.ArrayList;

public class CardController {

    @FXML public Label progressLabel;
    @FXML public Label cardFrontLabel;
    @FXML public Label cardBackLabel;

    ArrayList<Card> cards;
    Card currentCard;
    int currentCardIndex = 0;

    public static Scene getLearningScene(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(CardController.class.getResource("/Card.fxml"));
            Parent root = loader.load();
            return new Scene(root, 800, 600);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @FXML
    private void initialize() {
        try {
            cards = Database.getAllCardsFromUserId(Main.getCurrentUser().getId());
            updateCard();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public void updateCard() {
        currentCard = cards.get(currentCardIndex);
        progressLabel.setText(currentCardIndex + 1 + "/" + cards.size());
        cardFrontLabel.setText(currentCard.getFront());
        cardBackLabel.setText(""); // Rückseite bei jedem Kartenwechsel leeren
    }

    public void nextCard(ActionEvent actionEvent) {
        if (currentCardIndex < cards.size() - 1) {
            currentCardIndex++;
            updateCard();
        }
    }

    public void previousCard(ActionEvent actionEvent) {
        if (currentCardIndex > 0) {
            currentCardIndex--;
            updateCard();
        }
    }

    public void didNotKnowCard(ActionEvent actionEvent) {
    }

    public void knewCard(ActionEvent actionEvent) {
    }

    public void flipCard(ActionEvent actionEvent) {
        cardBackLabel.setText(currentCard.getBack());
    }
}
