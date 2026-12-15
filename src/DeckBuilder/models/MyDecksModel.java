package DeckBuilder.models;

import DeckBuilder.DTO.Deck;
import java.util.ArrayList;
import java.util.List;

public class MyDecksModel {

    private List<Deck> decks;
    private Deck selectedDeck;

    public MyDecksModel() {
        this.decks = new ArrayList<>();
    }

    public List<Deck> getDecks() {
        return new ArrayList<>(decks);
    }

    public void setDecks(List<Deck> decks) {
        if (decks != null) {
            this.decks = new ArrayList<>(decks);
        }
    }

    public void addDeck(Deck deck) {
        if (deck != null) {
            decks.add(deck);
        }
    }

    public boolean removeDeck(Deck deck) {
        return decks.remove(deck);
    }
    public Deck getSelectedDeck()
    {
        return selectedDeck;
    }

    public void setSelectedDeck(Deck selectedDeck) {
        this.selectedDeck = selectedDeck;
    }
}