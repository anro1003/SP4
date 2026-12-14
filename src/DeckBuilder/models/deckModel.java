package DeckBuilder.models;

public class deckModel {
    private TCGDatabaseManager database;
    private Deck deck;
    private final StringProperty deckName = new SimpleStringProperty();
    private final ObservableList<Card> cards = FXCollections.observableArrayList();

    public DeckModel() {
        this.database = TCGDatabaseManager.singleton;
    }

}
