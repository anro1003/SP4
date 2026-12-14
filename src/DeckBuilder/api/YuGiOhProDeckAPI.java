package DeckBuilder.api;

import DeckBuilder.DTO.Card;
import DeckBuilder.DTO.YuGiOhCard;
import DeckBuilder.api.json.*;
import DeckBuilder.exceptions.InvalidJSONException;
import DeckBuilder.api.models.YGOProAPICard;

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
            ArrayList<YGOProAPICard> cards = new ArrayList<>();
            long timerStart = System.currentTimeMillis();
            JSONData data = JSONParser.parseJson(jsonData);
            long timerEnd = System.currentTimeMillis();
            System.out.println("JSON Parsed!! - Took: " + (timerEnd-timerStart)/1000 + " Seconds");
            JSONDataEntry<JSONArray> arrayDataEntry = ((JSONDataEntry<JSONArray>)data.getAt("data"));
            System.out.println("Processing Data array of: " + arrayDataEntry.getData().size() + " entries... This may take a while...");
            for(int i = 0; i < arrayDataEntry.getData().size(); i++)
            {
                YGOProAPICard card = new YGOProAPICard();
                JSONDataEntry entry = arrayDataEntry.getData().get(i);
                JSONObject obj = ((JSONObject)entry.getData());
                card.archeType = obj.getAtReplaceNullWithEmptyString("arche_type").toString();
                card.atk = Integer.parseInt(obj.getAtReplaceNullWithEmptyString("atk").toString());
                card.attribute = obj.getAtReplaceNullWithEmptyString("attribute").toString();
                card.def = Integer.parseInt(obj.getAtReplaceNullWithEmptyString("atk").toString());
                card.frameType = obj.getAtReplaceNullWithEmptyString("frameType").toString();
                card.desc = obj.getAtReplaceNullWithEmptyString("desc").toString();
                card.humanReadableCardType = obj.getAtReplaceNullWithEmptyString("humanReadableCardType").toString();
                card.url = obj.getAtReplaceNullWithEmptyString("ygoprodeck_url").toString();
                card.type = obj.getAtReplaceNullWithEmptyString("type").toString();
                card.typeLine = obj.getAtReplaceNullWithEmptyString("typeline").toString();
                card.level = Integer.parseInt(obj.getAtReplaceNullWithEmptyString("desc").toString());
                card.name = obj.getAtReplaceNullWithEmptyString("name").toString();

                card.imageUrls = new ArrayList<>();

                try {

                    JSONDataEntry<JSONArray> cardImageUrlObj = (JSONDataEntry<JSONArray>) obj.getAtReplaceNullWithEmptyString("card_images");
                    JSONArray cardImages = cardImageUrlObj.getData();

                    for (int z = 0; z < cardImages.size(); z++) {
                        card.imageUrls.add(((JSONObject) cardImages.get(z).getData()).getAtReplaceNullWithEmptyString("image_url").toString());
                    }
                }
                catch(Exception e)
                {
                    System.err.println("Failed to fetch images for card: " + card.name + " attempting to ignore");
                }
            }

            return transformToNonApiVersion(cards);

        }
        catch (InvalidJSONException e)
        {
            e.printStackTrace();
            throw new RuntimeException("Failed to parse data from YGOProDeck API - Invalid JSON.. ex: " + e.getMessage());
        }
    }

    public ArrayList<Card> transformToNonApiVersion(ArrayList<YGOProAPICard> ygoProdeckApiCards)
    {
        ArrayList<Card> cards = new ArrayList<>();
        for(YGOProAPICard prodeckCard : ygoProdeckApiCards)
        {
            cards.add(new YuGiOhCard(prodeckCard.name,prodeckCard.desc,prodeckCard.atk,prodeckCard.def));
        }
        return cards;
    }
}
