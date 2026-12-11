package api;

import DeckBuilder.DTO.Card;
import DeckBuilder.exceptions.InvalidJSONException;
import api.json.JSONData;
import api.json.JSONParser;

import java.io.IOException;
import java.util.ArrayList;

public class YuGiOhProDeckAPI extends Api implements CardDataAPI
{
    private static final String apiBase = "https://db.ygoprodeck.com/api";
    private static final String apiVersion = "v7";
    // anro1003 says: I found the API documentation at: https://ygoprodeck.com/api-guide/
    public YuGiOhProDeckAPI()
    {
        super(YuGiOhProDeckAPI.apiBase+"/"+YuGiOhProDeckAPI.apiVersion);

    }


    @Override
    public ArrayList<Card> getAllCards()
    {
        //Endpoint "cardinfo.php"
        ApiResponse response = null;
        try {
            response = this.get("cardinfo.php");
        }
        catch (IOException ioException) {
            System.err.println("[" + getClass().getName() + "] - HTTP request was interrupted - No cards could be loaded...");
            System.err.println(ioException.getMessage());
            return new ArrayList<>();
        }
        catch (InterruptedException ex)
        {
            System.err.println("[" + getClass().getName() + "] - HTTP request was interrupted - No cards could be loaded...");
            System.err.println(ex.getMessage());
            return new ArrayList<>();
        }
        return parseCardJson(response.getResponseBody());
    }

    private ArrayList<Card> parseCardJson(String jsonData)
    {
        //TODO
        try {
            JSONData data = JSONParser.parseJson(jsonData);
        }
        catch (InvalidJSONException e)
        {
            e.printStackTrace();
            throw new RuntimeException("Failed to parse data from YGOProDeck API - Invalid JSON.. ex: " + e.getMessage());
        }
        return null;
    }
}
