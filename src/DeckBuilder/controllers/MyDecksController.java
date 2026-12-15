package DeckBuilder.controllers;

import DeckBuilder.enums.CardType;
import DeckBuilder.DTO.Card;
import DeckBuilder.DTO.YuGiOhCard;
import DeckBuilder.Singletons.TCGDataBaseManager;
import DeckBuilder.controllers.Controller;
import DeckBuilder.Singletons.SceneManager;
import DeckBuilder.models.MyDecksModel;
import DeckBuilder.DTO.Deck;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
import javafx.scene.image.Image;
import javafx.scene.control.TextInputDialog;

import java.util.Map;


public class MyDecksController extends Controller {
    public MyDecksController() {
        super("/ui/MyDecksView.fxml");
    }

    private MyDecksModel model;

    @FXML
    private StackPane deckPopupOverlay;

    @FXML
    private Label deckNameLabel;

    @FXML
    private Label cardCountLabel;

    @FXML
    private StackPane cardInfoOverlay;

    @FXML
    private ImageView largeCardImage;

    @FXML
    private Label cardNameLabel;

    @FXML
    private VBox cardAttributes;

    @FXML
    private GridPane deckGrid;

    @FXML
    private GridPane cardGrid;

    @FXML
    public void initialize() {
        model = new MyDecksModel();

        deckPopupOverlay.setVisible(false);
        cardInfoOverlay.setVisible(false);
        cardInfoOverlay.setMouseTransparent(true);

        loadCardsInBackground();
    }

    private void openDeckPopup(Deck deck) {
        model.setSelectedDeck(deck);

        updateDeckInfo(deck);
        displayCards(deck);
        deckPopupOverlay.setVisible(true);
    }

    private void displayCards(Deck deck) {
        clearCardGrid();

        List<Card> cards = deck.getCards();

        if (cards.isEmpty()) {
            Label emptyLabel = new Label("This deck has no cards yet.");
            cardGrid.add(emptyLabel, 0, 0);
            return;
        }

        for (int i = 0; i < cards.size(); i++) {
            Card card = cards.get(i);

            String imageUrl = null;

            if (card instanceof YuGiOhCard) {
                YuGiOhCard ygoCard = (YuGiOhCard) card;
                imageUrl = ygoCard.getFirstImageUrl();
            }

            Button cardButton = new Button(card.getName());

            String finalImageUrl = imageUrl;

            cardButton.setOnMouseEntered(event -> showCardInfo(
                    card.getName(),
                    finalImageUrl,
                    getCardAttributes(card)
            ));

            cardButton.setOnMouseExited(event -> hideCardInfo());

            cardButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

            addCardToGrid(cardButton, i);
        }
    }

    @FXML
    private void closeDeckPopup() {

        deckPopupOverlay.setVisible(false);
        cardInfoOverlay.setVisible(false);

        clearDeckInfo();
        clearCardInfo();
    }

    private void showCardInfo(
            String cardName,
            String imageUrl,
            Map<String, String> attributes) {

        cardNameLabel.setText(cardName);
        if (imageUrl != null && !imageUrl.isBlank()) {
            largeCardImage.setImage(new Image(imageUrl, true));
        } else {
            largeCardImage.setImage(null);
        }
        displayCardAttributes(attributes);
        cardInfoOverlay.setVisible(true);
    }

    private void displayCardAttributes(Map<String, String> attributes) {
        cardAttributes.getChildren().clear();

        for (Map.Entry<String, String> attribute : attributes.entrySet()) {
            Label attributeLabel = new Label(
                    attribute.getKey() + ": " + attribute.getValue()
            );

            cardAttributes.getChildren().add(attributeLabel);
        }
    }

    private void hideCardInfo() {
        cardInfoOverlay.setVisible(false);
        clearCardInfo();
    }

    private void clearDeckGrid() {
        deckGrid.getChildren().clear();
    }

    private void clearCardGrid() {
        cardGrid.getChildren().clear();
    }

    private void addDeckToGrid(javafx.scene.Node deckNode, int index) {
        int columns = 7;

        int column = index % columns;
        int row = index / columns;

        deckGrid.add(deckNode, column, row);
    }

    private void addCardToGrid(javafx.scene.Node cardNode, int index) {
        int columns = 8;

        int column = index % columns;
        int row = index / columns;

        cardGrid.add(cardNode, column, row);
    }

    private void clearCardInfo() {
        cardNameLabel.setText("");
        largeCardImage.setImage(null);
        cardAttributes.getChildren().clear();
    }

    private void clearDeckInfo() {
        deckNameLabel.setText("");
        cardCountLabel.setText("");
        clearCardGrid();
    }

    private Button createDeckButton(Deck deck) {
        Button deckButton = new Button(deck.getName());

        deckButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        deckButton.setOnAction(event -> {
            openDeckPopup(deck);
        });

        return deckButton;
    }

    private void displayDeck(Deck deck, int index) {
        Button deckButton = createDeckButton(deck);

        addDeckToGrid(deckButton, index);
    }

    private void displayAllDecks() {
        clearDeckGrid();

        List<Deck> decks = model.getDecks();

        for (int i = 0; i < decks.size(); i++) {
            Deck deck = decks.get(i);
            displayDeck(deck, i);
        }
    }
    @FXML
    private void deleteDeck() {
        if (model.getSelectedDeck() == null) {
            return;
        }

        model.removeDeck(model.getSelectedDeck());

        model.setSelectedDeck(null);

        closeDeckPopup();
        displayAllDecks();
    }

    @FXML
    private void createDeck() {
        DeckEditorController controller =
                (DeckEditorController) SceneManager.singleton.changeScene("DeckEditorView");

        controller.createNewDeck();
    }

    @FXML
    private void editDeck() {
        if (model.getSelectedDeck() == null) {
            return;
        }

        DeckEditorController controller =
                (DeckEditorController) SceneManager.singleton.changeScene("DeckEditorView");

        controller.setDeck(model.getSelectedDeck());
    }

    private Map<String, String> getCardAttributes(Card card) {
        Map<String, String> attributes = new LinkedHashMap<>();

        addAttribute(attributes, "Description", card.getDesc());
        addAttribute(attributes, "Card Type", card.getCardType().toString());

        if (card instanceof YuGiOhCard) {
            YuGiOhCard ygoCard = (YuGiOhCard) card;

            addAttribute(attributes, "ATK", String.valueOf(ygoCard.getAtk()));
            addAttribute(attributes, "DEF", String.valueOf(ygoCard.getDef()));
            addAttribute(attributes, "Level", String.valueOf(ygoCard.getLevel()));
            addAttribute(attributes, "Race", ygoCard.getRace());
            addAttribute(attributes, "Attribute", ygoCard.getAttribute());
            addAttribute(attributes, "Archetype", ygoCard.getArcheType());
        }

        return attributes;
    }

    private void addAttribute(Map<String, String> attributes, String name, String value) {
        if (value != null && !value.isBlank()) {
            attributes.put(name, value);
        }
    }

    private void updateDeckInfo(Deck deck) {
        deckNameLabel.setText(deck.getName());
        cardCountLabel.setText(deck.getCardCount() + " cards");
    }

    public void loadDecks(List<Deck> decks) {
        model.setDecks(decks);
        displayAllDecks();
    }

    private ArrayList<Card> loadAvailableCards() {
        return TCGDataBaseManager.singleton.getCards(CardType.YUGIOH);
    }

    private void createTestDecks(ArrayList<Card> availableCards) {

        if (availableCards == null || availableCards.isEmpty()) {
            System.out.println("No cards were loaded from the API.");
            return;
        }

        for (int i = 0; i < 6; i++) {
            Deck deck = new Deck("Test Deck " + (i + 1));
            int cardCount = 40 + (i * 4);

            for (int j = 0; j < cardCount; j++) {
                deck.addCard(availableCards.get(
                        (i * 60 + j) % availableCards.size()
                ));
            }

            model.addDeck(deck);
        }

        displayAllDecks();
    }

    private void loadCardsInBackground() {
        Task<ArrayList<Card>> task = new Task<>() {
            @Override
            protected ArrayList<Card> call() {
                return loadAvailableCards();
            }
        };

        task.setOnSucceeded(event -> {
            ArrayList<Card> availableCards = task.getValue();
            createTestDecks(availableCards);
        });

        task.setOnFailed(event -> {
            task.getException().printStackTrace();
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }

}
