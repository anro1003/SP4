package DeckBuilder.DTO;

import DeckBuilder.enums.CardType;

import java.util.ArrayList;

public class YuGiOhCard extends Card {

    private int atk;
    private int def;

    private ArrayList<String> imageUrls;

    public YuGiOhCard(String name, String desc, int atk, int def)
    {
        super(name,desc, CardType.YUGIOH);
        this.atk = atk;
        this.def = def;
    }

    public int getAtk()
    {
        return atk;
    }

    public int getDef()
    {
        return def;
    }

    public ArrayList<String> getImageUrls()
    {
        return imageUrls;
    }
}
