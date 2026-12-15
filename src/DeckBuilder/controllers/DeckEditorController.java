package DeckBuilder.controllers;

import DeckBuilder.DTO.Deck;
import DeckBuilder.controllers.Controller;
import DeckBuilder.Singletons.SessionManager;
import javafx.fxml.FXML;

public class DeckEditorController extends Controller {
    public DeckEditorController() {
        super("/ui/DeckEditorView.fxml");
    }

    private Deck currentDeck;

    @FXML
    public void initialize(){
        System.out.println(SessionManager.singleton.getUser().getUsername());
    }

    public void setDeck(Deck deck) {
        this.currentDeck = deck;
    }

    public void createNewDeck() {
        currentDeck = new Deck("New Deck");
    }

    public Deck getCurrentDeck() {
        return currentDeck;
    }

    public boolean hasDeck() {
        return currentDeck != null;
    }
}
