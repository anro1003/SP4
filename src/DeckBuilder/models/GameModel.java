package DeckBuilder.models;

import DeckBuilder.Singletons.SessionManager;

public class GameModel {
    public void selectTCG(String tcg) {
        SessionManager.singleton.setSelectedTCG(tcg);
    }
}
