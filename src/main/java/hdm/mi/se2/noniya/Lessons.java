package hdm.mi.se2.noniya;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.sql.SQLException;
import java.util.ArrayList;

public class Lessons {

    public static class Exercise {
        int type;
        String question, solution;
        String[] choices;
        String[] solutions;

        public Exercise(int type, String question, String solution, String[] choices) {
            this.type = type;
            this.question = question;
            this.solution = solution;
            this.choices = choices;
        }

        public Exercise(int type, String question, String[] solutions) {
            this.type = type;
            this.question = question;
            this.solutions = solutions;
        }
    }

    @FXML private VBox questionContainer;
    @FXML private ProgressBar progressBar;
    @FXML private Label lblFeedback;

    private Stage primaryStage;
    private String username;
    private ArrayList<Exercise> currentQuestions;
    private int startCount;
    private boolean isErrorMode;
    private int currentLesson;

    // Kein Abschnittsfortschritt — nur für die freie Lektionsauswahl
    public Scene getLessonsSceneForTopic(Stage primaryStage, String username, ArrayList<Exercise> questions) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Lessons.fxml"));
            Parent root = loader.load();
            Lessons controller = loader.getController();
            controller.initDataForTopic(primaryStage, username, questions);
            return new Scene(root, 800, 600);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void initDataForTopic(Stage stage, String user, ArrayList<Exercise> questions) {
        this.primaryStage = stage;
        this.username = user;
        this.isErrorMode = false;
        this.currentLesson = -1; // -1 = freier Themenmodus, kein Abschnitts-Tracking
        this.currentQuestions = new ArrayList<>(questions);
        this.startCount = currentQuestions.size();
        showQuestion();
    }

    public Scene getLessonsScene(Stage primaryStage, String username, boolean errorModeOnly) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Lessons.fxml"));
            Parent root = loader.load();
            Lessons controller = loader.getController();
            controller.initData(primaryStage, username, errorModeOnly);
            return new Scene(root, 800, 600);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void initData(Stage stage, String user, boolean errorModeOnly) {
        this.primaryStage = stage;
        this.username = user;
        this.isErrorMode = errorModeOnly;

        if (errorModeOnly) {
            // Eigene Kopie, da evaluateAnswer die errorList während der Sitzung modifiziert
            currentQuestions = new ArrayList<>(UserSession.errorList);
            startCount = currentQuestions.size();
        } else {
            if (UserSession.currentQuestions == null || UserSession.currentQuestions.isEmpty()) {
                UserSession.currentQuestions = new ArrayList<>();
                if (!UserSession.section1Complete) {
                    UserSession.currentQuestions.addAll(Questions.getSection1());
                    currentLesson = 1;
                } else if (!UserSession.section2Complete) {
                    UserSession.currentQuestions.addAll(Questions.getSection2());
                    currentLesson = 2;
                } else if (!UserSession.section3Complete) {
                    UserSession.currentQuestions.addAll(Questions.getSection3());
                    currentLesson = 3;
                } else if (!UserSession.section4Complete) {
                    UserSession.currentQuestions.addAll(Questions.getSection4());
                    currentLesson = 4;
                } else if (!UserSession.section5Complete) {
                    UserSession.currentQuestions.addAll(Questions.getSection5());
                    currentLesson = 5;
                } else {
                    UserSession.currentQuestions.addAll(Questions.getReview());
                    currentLesson = 99; // Sentinel: alle Abschnitte abgeschlossen, alle Fragen wiederholen
                }
            }
            currentQuestions = UserSession.currentQuestions;
            startCount = currentQuestions.size();
        }

        showQuestion();
    }

    private void showQuestion() {
        questionContainer.getChildren().clear();
        updateProgressBar();

        if (currentQuestions.isEmpty()) {
            if (isErrorMode) {
                if (UserSession.errorList.isEmpty()) {
                    Label lblWin = new Label("Nice! You corrected all your mistakes.");
                    lblWin.setStyle("-fx-font-size: 18px; -fx-text-fill: green;");
                    Button btnBack = new Button("Back to Menu");
                    btnBack.setOnAction(e -> handleBack());
                    questionContainer.getChildren().addAll(lblWin, btnBack);
                } else {
                    Label lblWin = new Label("You still have " + UserSession.errorList.size() + " mistake(s).\nTry again!");
                    lblWin.setStyle("-fx-font-size: 18px; -fx-text-fill: orange;");
                    lblWin.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
                    Button btnRetry = new Button("Restart Error List");
                    btnRetry.setOnAction(e -> primaryStage.setScene(getLessonsScene(primaryStage, username, true)));
                    Button btnBack = new Button("Back to Menu");
                    btnBack.setOnAction(e -> handleBack());
                    questionContainer.getChildren().addAll(lblWin, btnRetry, btnBack);
                }
            } else {
                Label lblWin = new Label();
                lblWin.setStyle("-fx-font-size: 18px;");
                Button btnNext = new Button();

                if (currentLesson == -1) {
                    lblWin.setText("Lesson complete!");
                    lblWin.setStyle("-fx-text-fill: green;");
                    btnNext.setText("Back to Lesson Selection");
                    btnNext.setOnAction(e -> primaryStage.setScene(
                            LessonSelectController.getLessonSelectScene(primaryStage, username)));
                } else if (currentLesson == 1) {
                    UserSession.section1Complete = true;
                    lblWin.setText("Great! Section 1 complete.");
                    lblWin.setStyle("-fx-text-fill: green;");
                    btnNext.setText("Start Next Level (Section 2)");
                    btnNext.setOnAction(e -> startNextLevel());
                } else if (currentLesson == 2) {
                    UserSession.section2Complete = true;
                    lblWin.setText("Awesome! Section 2 complete.");
                    lblWin.setStyle("-fx-text-fill: green;");
                    btnNext.setText("Start Next Level (Section 3)");
                    btnNext.setOnAction(e -> startNextLevel());
                } else if (currentLesson == 3) {
                    UserSession.section3Complete = true;
                    lblWin.setText("Excellent! Section 3 complete.");
                    lblWin.setStyle("-fx-text-fill: green;");
                    btnNext.setText("Start Next Level (Section 4)");
                    btnNext.setOnAction(e -> startNextLevel());
                } else if (currentLesson == 4) {
                    UserSession.section4Complete = true;
                    lblWin.setText("Fantastic! Section 4 complete.");
                    lblWin.setStyle("-fx-text-fill: green;");
                    btnNext.setText("Start Next Level (Section 5)");
                    btnNext.setOnAction(e -> startNextLevel());
                } else if (currentLesson == 5) {
                    UserSession.section5Complete = true;
                    lblWin.setText("Congratulations! You completed all levels!");
                    btnNext.setText("Back to Menu");
                    btnNext.setOnAction(e -> handleBack());
                } else {
                    lblWin.setText("Review complete!");
                    btnNext.setText("Back to Menu");
                    btnNext.setOnAction(e -> handleBack());
                }
                questionContainer.getChildren().addAll(lblWin, btnNext);
            }
            return;
        }

        Exercise ex = currentQuestions.get(0);
        Label q = new Label(ex.question);
        q.setStyle("-fx-font-size: 18px;");
        q.setWrapText(true);
        q.setMaxWidth(600);
        q.setAlignment(Pos.CENTER);
        q.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
        questionContainer.getChildren().add(q);

        // 1 = Multiple Choice, 2 = Texteingabe, 3 = Mehrere Lücken, 4 = Wörter sortieren
        if (ex.type == 1) {
            HBox buttonBox = new HBox(10);
            buttonBox.setAlignment(Pos.CENTER);
            for (String s : ex.choices) {
                Button b = new Button(s);
                b.setPrefWidth(120);
                b.setStyle("-fx-font-size: 14px;");
                b.setOnAction(e -> checkAnswer(s));
                buttonBox.getChildren().add(b);
            }
            questionContainer.getChildren().add(buttonBox);

        } else if (ex.type == 2) {
            TextField tf = new TextField();
            tf.setMaxWidth(200);
            tf.setStyle("-fx-font-size: 14px;");
            Button b = new Button("Check");
            b.setOnAction(e -> checkAnswer(tf.getText().trim()));
            HBox inputBox = new HBox(10, tf, b);
            inputBox.setAlignment(Pos.CENTER);
            questionContainer.getChildren().add(inputBox);

        } else if (ex.type == 3) {
            HBox gapBox = new HBox(20);
            gapBox.setAlignment(Pos.CENTER);
            ArrayList<TextField> fields = new ArrayList<>();
            for (int i = 0; i < ex.solutions.length; i++) {
                TextField tf = new TextField();
                tf.setPrefWidth(100);
                tf.setStyle("-fx-font-size: 14px;");
                fields.add(tf);
                gapBox.getChildren().add(tf);
            }
            Button btn = new Button("Check");
            btn.setStyle("-fx-font-size: 14px;");
            btn.setOnAction(e -> {
                boolean allCorrect = true;
                for (int i = 0; i < fields.size(); i++) {
                    if (!fields.get(i).getText().trim().equalsIgnoreCase(ex.solutions[i])) {
                        allCorrect = false;
                    }
                }
                evaluateAnswer(allCorrect, ex);
            });
            questionContainer.getChildren().addAll(gapBox, btn);

        } else if (ex.type == 4) {
            Label hint = new Label("Form the correct sentence:");
            hint.setStyle("-fx-font-size: 14px; -fx-font-style: italic; -fx-text-fill: #555555;");
            TextField tf = new TextField();
            tf.setPrefWidth(400);
            tf.setMaxWidth(400);
            tf.setStyle("-fx-font-size: 14px;");
            Button btn = new Button("Check");
            btn.setStyle("-fx-font-size: 14px;");
            btn.setOnAction(e -> checkAnswer(tf.getText().trim()));
            VBox wBox = new VBox(10, hint, tf, btn);
            wBox.setAlignment(Pos.CENTER);
            questionContainer.getChildren().add(wBox);
        }
    }

    private void startNextLevel() {
        // null: initData lädt beim nächsten Aufruf den folgenden Abschnitt
        UserSession.currentQuestions = null;
        primaryStage.setScene(getLessonsScene(primaryStage, username, false));
    }

    private void checkAnswer(String answer) {
        Exercise ex = currentQuestions.get(0);
        // Satzzeichen und Leerzeichen normalisieren für Typ-4-Vergleich
        String cleanedAnswer = answer.toLowerCase().replaceAll("[.?! ]", "");
        String cleanedSolution = ex.solution.toLowerCase().replaceAll("[.?! ]", "");
        evaluateAnswer(cleanedAnswer.equals(cleanedSolution), ex);
    }

    private void evaluateAnswer(boolean correct, Exercise ex) {
        if (correct) {
            UserSession.errorList.removeIf(e -> e.question.equals(ex.question));
            try {
                Database.addStars(Main.getCurrentUser().getId(), 1);
            } catch (SQLException e) {
                System.out.println(e);
            }
            lblFeedback.setText("Correct! +1 ★");
            lblFeedback.setStyle("-fx-text-fill: green; -fx-font-size: 14px;");
        } else {
            boolean alreadyInList = false;
            for (Exercise e : UserSession.errorList) {
                if (e.question.equals(ex.question)) {
                    alreadyInList = true;
                    break;
                }
            }
            if (!alreadyInList) {
                UserSession.errorList.add(ex);
            }
            lblFeedback.setText("Wrong!");
            lblFeedback.setStyle("-fx-text-fill: red; -fx-font-size: 14px;");
        }
        currentQuestions.remove(0);
        showQuestion();
    }

    private void updateProgressBar() {
        if (startCount == 0) return;
        double done = startCount - currentQuestions.size();
        progressBar.setProgress(done / startCount);
    }

    @FXML
    private void handleBack() {
        if (currentLesson == -1) {
            primaryStage.setScene(LessonSelectController.getLessonSelectScene(primaryStage, username));
        } else {
            MainMenu menu = new MainMenu();
            primaryStage.setScene(menu.getMainMenuScene(primaryStage, username));
        }
    }
}
