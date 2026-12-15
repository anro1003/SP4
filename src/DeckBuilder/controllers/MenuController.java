package DeckBuilder.controllers;

import DeckBuilder.controllers.Controller;
import DeckBuilder.Singletons.SceneManager;
import DeckBuilder.Singletons.SessionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MenuController extends Controller {
    public MenuController() {
        super("/ui/MenuView.fxml");
    }

    @FXML
    private Label selectedTCGLabel;

    @FXML
    private void openMyDecks(ActionEvent actionEvent) {
        SceneManager.singleton.changeScene("MyDecksView");
    }

    @FXML
    private void openBestDecks(ActionEvent actionEvent) {
        SceneManager.singleton.changeScene("DeckStatisticsView");
    }

    @FXML
    private void openCardDatabase(ActionEvent actionEvent) {
        SceneManager.singleton.changeScene("CardDBView");
    }

    @FXML
    private void changeTCG(ActionEvent actionEvent) {
        SceneManager.singleton.changeScene("GameView");
    }

    @FXML
    private void logout(ActionEvent actionEvent) {
        SessionManager.singleton.logout();
        SceneManager.singleton.changeScene("LogInView");
    }

    @FXML
    public void initialize() {
        selectedTCGLabel.setText(SessionManager.singleton.getSelectedTCG());
    }

}
