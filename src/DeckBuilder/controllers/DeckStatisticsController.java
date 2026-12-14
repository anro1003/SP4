package DeckBuilder.controllers;
// en klasse, der styrer skærmen, hvor brugeren ser statistik for et deck.
// Den er Controller-delen i MVC: den mellemled mellem det brugeren ser og klikker på, og den logik og data, der ligger bagved.
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.control.Label;

public class DeckStatisticsController extends Controller {
    private DeckStatisticsModel model;
    @FXML private Label deckNameLabel;
    @FXML private Label cardCountLabel;
    @FXML private BarChart<String, Number> cardTypeChart;

    public DeckStatisticsController(String resourcePath) {
        super(resourcePath);
    }
}
