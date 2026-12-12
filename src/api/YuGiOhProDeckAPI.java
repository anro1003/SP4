package api;

import DeckBuilder.DTO.Card;
import DeckBuilder.exceptions.InvalidJSONException;
import api.json.JSONArray;
import api.json.JSONData;
import api.json.JSONDataEntry;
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
        System.out.println("JSON data downloaded from API - Starting parse... - YGOProDeck has over 22MB of Raw JSON, and Anton has not optimized his code\nThis will take a long while... Have a cup of coffee or something...");
        try {
            long timerStart = System.currentTimeMillis();
            JSONData data = JSONParser.parseJson(jsonData);
            long timerEnd = System.currentTimeMillis();
            System.out.println("JSON Parsed!! - Took: " + (timerEnd-timerStart)/1000 + " Seconds");
            JSONDataEntry<JSONArray> arrayDataEntry = ((JSONDataEntry<JSONArray>)data.getAt("data"));
            System.out.println("Processing Data array of: " + arrayDataEntry.getData().size() + " entries... This may take a while...");
            for(int i = 0; i < arrayDataEntry.getData().size(); i++)
            {
                JSONDataEntry entry = arrayDataEntry.getData().get(i);
            }

        }
        catch (InvalidJSONException e)
        {
            e.printStackTrace();
            throw new RuntimeException("Failed to parse data from YGOProDeck API - Invalid JSON.. ex: " + e.getMessage());
        }

        return null;
    }
}
