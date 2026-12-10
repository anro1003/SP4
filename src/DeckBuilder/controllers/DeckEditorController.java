package DeckBuilder.controllers;

import DeckBuilder.Singletons.SessionManager;
import javafx.fxml.FXML;

public class DeckEditorController {
    @FXML
    public void initialize(){
        System.out.println(SessionManager.singleton.getUser().getUsername());
    }
}
