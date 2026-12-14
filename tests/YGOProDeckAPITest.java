import DeckBuilder.DTO.Card;
import DeckBuilder.DTO.YuGiOhCard;
import DeckBuilder.api.YuGiOhProDeckAPI;

import java.util.ArrayList;

public class YGOProDeckAPITest {
    private YuGiOhProDeckAPI api;
    public YGOProDeckAPITest()
    {
        this.api = new YuGiOhProDeckAPI();
    }
    public void sanityTest()
    {
        ArrayList<Card> cards = api.getAllCards();
        System.out.println(cards);
        for(int i = 0; i < cards.size(); i++)
        {
            System.out.println((YuGiOhCard)cards.get(i));
        }
    }

}
