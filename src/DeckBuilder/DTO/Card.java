package DeckBuilder.DTO;

import DeckBuilder.enums.CardType;

public abstract class Card
{

    protected String name;
    protected String desc;
    private CardType cardType;
    public Card(String name, String desc, CardType type)
    {
        this.name = name;
        this.desc = desc;
        this.cardType = type;
    }
}
