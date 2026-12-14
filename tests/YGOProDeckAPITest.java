import DeckBuilder.api.YuGiOhProDeckAPI;

public class YGOProDeckAPITest {
    private YuGiOhProDeckAPI api;
    public YGOProDeckAPITest()
    {
        this.api = new YuGiOhProDeckAPI();
    }
    public void sanityTest()
    {
        api.getAllCards();
    }

}
