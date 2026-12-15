package DeckBuilder.controllers;

import DeckBuilder.controllers.Controller;
import DeckBuilder.Singletons.SceneManager;
import DeckBuilder.Singletons.SessionManager;
import DeckBuilder.models.GameModel;
import javafx.fxml.FXML;


public class GameController extends Controller {
    public GameController() {
        super("/ui/GameView.fxml");
    }

    private GameModel model = new GameModel();

    @FXML
    private void selectPokemonPocket() {
        selectTCG("PokemonPocket");
    }

    @FXML
    private void selectYugioh() {
        selectTCG("YU-GI-OH");
    }

    @FXML
    private void selectPokemonTcg() {
        selectTCG("PokemonTCG");
    }

    @FXML
    private void selectLorcana() {
        selectTCG("Lorcana");
    }

    @FXML
    private void selectDragonballSuper() {
        selectTCG("DragonballSuper");
    }

    @FXML
    private void selectStarwarsUnlimited() {
        selectTCG("Starwars");
    }

    @FXML
    private void selectOnePiece() {
        selectTCG("OnePiece");
    }

    @FXML
    private void selectDragonballFusion() {
        selectTCG("DragonballFusion");
    }

    @FXML
    private void selectBattleSpiritsSaga() {
        selectTCG("BattleSpirits");
    }

    @FXML
    private void selectRiftbound() {
        selectTCG("Riftbound");
    }

    @FXML
    private void selectDigimon() {
        selectTCG("Digimon");
    }

    @FXML
    private void selectGundam() {
        selectTCG("Gundam");
    }

    private void selectTCG(String tcg) {
        model.selectTCG(tcg);
        SceneManager.singleton.changeScene("MenuView");
        System.out.println(SessionManager.singleton.getSelectedTCG());
    }
}
