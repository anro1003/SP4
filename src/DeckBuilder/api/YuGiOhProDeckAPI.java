package DeckBuilder.api;

import DeckBuilder.DTO.Card;
import DeckBuilder.DTO.YuGiOhCard;
import DeckBuilder.Helpers.FileIO;
import DeckBuilder.api.json.*;
import DeckBuilder.exceptions.InvalidJSONException;
import DeckBuilder.api.models.YGOProAPICard;
import javafx.concurrent.Task;

import java.io.IOException;
import java.util.ArrayList;

public class YuGiOhProDeckAPI extends Api implements CardDataAPI,WarmCachable
{
    private static final String apiBase = "https://db.ygoprodeck.com/api";
    private static final String apiVersion = "v7";
    private static final String cacheFile = "ygoCache.json";
    private Thread fullLoadTask = null;
    private Thread warmUpTask = null;
    private long warmCacheLoadTime = -1;
    private ArrayList<Card> warmCache = new ArrayList<>();
    // anro1003 says: I found the API documentation at: https://ygoprodeck.com/api-guide/
    public YuGiOhProDeckAPI()
    {
        super(YuGiOhProDeckAPI.apiBase+"/"+YuGiOhProDeckAPI.apiVersion);

    }


    @Override
    public ArrayList<Card> getAllCards()
    {
        if(FileIO.fileExists(cacheFile))
        {
            if(!warmCache.isEmpty())
            {
                System.out.println("Cache is warm! - returning warm cache, and reloading cache in the background!");
                warmUpCache(false);
                return new ArrayList<>(warmCache);
            }
            System.out.println("Found YGOProDeckAPI Cache! - returning cached cards and starting background refresh task!");
            ArrayList<Card> cachedCards = getCachedCards();
            warmCache = new ArrayList<>(cachedCards);
            warmCacheLoadTime = System.currentTimeMillis();
            startCacheRefreshTask();
            return cachedCards;
        }
        System.out.println("No YGOProDeckAPI data cached - YGOProDeck has over 22MB of Raw JSON, and Anton has not optimized his code\nThis will take a long while... Have a cup of coffee or something...");
        ArrayList<Card> cards = parseCardJson(getAllCardsJson());
        generateCache(cards);
        return cards;

    }

    private void loadCache()
    {
        warmCache = getCachedCards();
        warmCacheLoadTime = System.currentTimeMillis();
    }

    @Override
    public void warmUpCache(boolean forced)
    {
        if(warmUpTask != null)
        {
            System.out.println("Warm up task already running! - Not starting another!");
            return;
        }
        if(!FileIO.fileExists(cacheFile))
        {
            startCacheRefreshTask();
            return;
        }
        if(warmCacheLoadTime == -1)
        {
            forced = true;
        }
        long timeNow = System.currentTimeMillis();
        long cacheTime = System.currentTimeMillis()-warmCacheLoadTime;
        boolean cacheExpired = timeNow-warmCacheLoadTime > 1000*100; //100 seconds live time
        if(forced || cacheExpired)
        {
            if(cacheExpired)
            {
                System.out.println("Cache expired - Getting new data from API!");
                startCacheRefreshTask();
            }
            System.out.println("YGOProDeckAPI - Force warming up new cache!");
            Task<Void> task = new Task<>() {
                @Override
                protected Void call() {
                    loadCache();
                    return null;
                }
            };

            task.setOnSucceeded(event -> {
                System.out.println("Cache has been warmed up!");
                warmUpTask = null;
            });

            task.setOnFailed(event -> {
                task.getException().printStackTrace();
                warmUpTask = null;
            });

            Thread thread = new Thread(task);
            thread.setDaemon(true);
            thread.start();
            warmUpTask = thread;
        }
    }

    private String getAllCardsJson()
    {
        //Endpoint "cardinfo.php"
        ApiResponse response = null;
        try {
            response = this.get("cardinfo.php");
        }
        catch (IOException ioException) {
            System.err.println("[" + getClass().getName() + "] - HTTP request was interrupted - No cards could be loaded...");
            System.err.println(ioException.getMessage());
            return null;
        }
        catch (InterruptedException ex)
        {
            System.err.println("[" + getClass().getName() + "] - HTTP request was interrupted - No cards could be loaded...");
            System.err.println(ex.getMessage());
            return null;
        }
        return response.getResponseBody();
    }

    private ArrayList<Card> parseCardJson(String jsonData)
    {
        try {
            ArrayList<YGOProAPICard> cards = new ArrayList<>();
            long timerStart = System.currentTimeMillis();
            QuickJson parser = new QuickJson(jsonData);
            JSONData data = parser.parseJson("cards");
            long timerEnd = System.currentTimeMillis();
            System.out.println("Full API JSON Parsed!! - Took: " + (timerEnd-timerStart) + " milliseconds");
            JSONDataEntry<JSONArray> arrayDataEntry = ((JSONDataEntry<JSONArray>)data.getAt("data"));
            System.out.println("Processing Data array of: " + arrayDataEntry.getData().size() + " entries... This may take a while...");
            for(int i = 0; i < arrayDataEntry.getData().size(); i++)
            {
                YGOProAPICard card = new YGOProAPICard();
                JSONDataEntry entry = arrayDataEntry.getData().get(i);
                JSONObject obj = ((JSONObject)entry.getData());
                card.archeType = obj.getAt("archetype") == null ? null : obj.getAt("archetype").getString();
                card.atk = obj.getAt("atk") == null ? -1 : obj.getAt("atk").getInt();
                card.attribute = obj.getAt("attribute") == null ? null : obj.getAt("attribute").getString();
                card.def = obj.getAt("def") == null ? -1 : obj.getAt("def").getInt();
                card.frameType = obj.getAt("frameType") == null ? null : obj.getAt("frameType").getString();
                card.desc = obj.getAt("desc") == null ? null : obj.getAt("desc").getString();
                card.humanReadableCardType = obj.getAt("humanReadableCardType") == null ? null : obj.getAt("humanReadableCardType").getString();
                card.url = obj.getAt("ygoprodeck_url") == null ? null : obj.getAt("ygoprodeck_url").getString();
                card.type = obj.getAt("type") == null ? null : obj.getAt("type").getString();
                card.typeLine = obj.getAt("typeline") == null ? null : obj.getAt("typeline").getArrayOfStringsOrStringAsString();
                card.level = obj.getAt("level") == null ? -1 : obj.getAt("level").getInt();
                card.name = obj.getAt("name") == null ? null : obj.getAt("name").getString();
                card.race = obj.getAt("race") == null ? null : obj.getAt("race").getString();

                card.imageUrls = new ArrayList<>();

                try {
                    JSONDataEntry<JSONArray> cardImageUrlObj = (JSONDataEntry<JSONArray>) obj.getAt("card_images");
                    if(cardImageUrlObj != null) {
                        JSONArray cardImages = cardImageUrlObj.getData();

                        for (int z = 0; z < cardImages.size(); z++) {
                            card.imageUrls.add(((JSONObject) cardImages.get(z).getData()).getAt("image_url").getString());
                        }
                    }
                }
                catch(Exception e)
                {
                    System.err.println("Failed to fetch images for card: " + card.name + " attempting to ignore");
                }
                cards.add(card);
            }

            return transformToNonApiVersion(cards);

        }
        catch (InvalidJSONException e)
        {
            e.printStackTrace();
            throw new RuntimeException("Failed to parse data from YGOProDeck API - Invalid JSON.. ex: " + e.getMessage());
        }
    }

    ArrayList<Card> getCachedCards()
    {
        long timerStart = System.currentTimeMillis();
        ArrayList<Card> cachedCards = new ArrayList<>();
        try {

            QuickJson parser = new QuickJson(FileIO.readData(cacheFile));
            JSONData parsedCache = parser.parseJson("cards");
            JSONDataEntry<JSONArray> arrayDataEntry = ((JSONDataEntry<JSONArray>) parsedCache.getAt("cards"));

            for (int i = 0; i < arrayDataEntry.getData().size(); i++) {

                JSONDataEntry entry = arrayDataEntry.getData().get(i);
                JSONObject obj = ((JSONObject) entry.getData());
                ArrayList<String> imgUrls = new ArrayList<>();
                try {
                    JSONDataEntry<JSONArray> cardImageUrlObj = (JSONDataEntry<JSONArray>) obj.getAt("imageUrls");
                    if (cardImageUrlObj != null) {
                        JSONArray cardImages = cardImageUrlObj.getData();

                        for (int z = 0; z < cardImages.size(); z++) {
                            imgUrls.add(cardImages.get(z).getString());
                        }
                    }
                } catch (Exception e) {
                    System.err.println("Failed to fetch images for card - attempting to ignore");
                    e.printStackTrace();
                }
                YuGiOhCard card = new YuGiOhCard(
                        obj.getAt("name") == null ? null : obj.getAt("name").getString(),
                        obj.getAt("desc") == null ? null : obj.getAt("desc").getString(),
                        obj.getAt("atk") == null ? -1 : obj.getAt("atk").getInt(),
                        obj.getAt("def") == null ? -1 : obj.getAt("def").getInt(),
                        imgUrls,
                        obj.getAt("level") == null ? -1 : obj.getAt("level").getInt(),
                        obj.getAt("race") == null ? null : obj.getAt("race").getString(),
                        obj.getAt("attribute") == null ? null : obj.getAt("attribute").getString(),
                        obj.getAt("type") == null ? null : obj.getAt("type").getString(),
                        obj.getAt("frameType") == null ? null : obj.getAt("frameType").getString(),
                        obj.getAt("humanReadableCardType") == null ? null : obj.getAt("humanReadableCardType").getString(),
                        obj.getAt("archeType") == null ? null : obj.getAt("archeType").getString(),
                        obj.getAt("typeLine") == null ? null : obj.getAt("typeLine").getArrayOfStringsOrStringAsString(),
                        obj.getAt("url") == null ? null : obj.getAt("url").getString()
                );

                cachedCards.add(card);
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        long timerEnd = System.currentTimeMillis();
        System.out.println("Cached JSON Parsed! - Took: " + (timerEnd-timerStart)+ " Milliseconds to load on disk cache!");
        return cachedCards;
    }

    public void cacheCards()
    {
        generateCache(parseCardJson(getAllCardsJson()));
    }
    public void startCacheRefreshTask()
    {
        if(fullLoadTask != null)
        {
            System.out.println("Full reload already running! - Not starting another!");
            return;
        }
        System.out.println("YGOProDeckAPI - Processing the full data in the background - This may take a long while!");
        Task<Void> task = new Task<>() {
            @Override
            protected Void call() {
                cacheCards();
                warmUpCache(true);
                return null;
            }
        };

        task.setOnSucceeded(event -> {
            System.out.println("Background YGOProDeckAPI data update complete!");
            fullLoadTask = null;
        });

        task.setOnFailed(event -> {
            task.getException().printStackTrace();
            fullLoadTask = null;
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
        fullLoadTask = thread;
    }
    public void generateCache(ArrayList<Card> ygoCards)
    {
        if(warmCache.isEmpty())
        {
            warmCache = new ArrayList<>(ygoCards);
            warmCacheLoadTime = System.currentTimeMillis();
        }
        String cacheJson = JSONEncoder.toJson(ygoCards.toArray());
        try {
            FileIO.writeData("ygoCache.json", cacheJson,false);
        }
        catch (Exception e)
        {
            System.err.println("Something went wrong");
            e.printStackTrace();
        }
    }
    public ArrayList<Card> transformToNonApiVersion(ArrayList<YGOProAPICard> ygoProdeckApiCards)
    {
        ArrayList<Card> cards = new ArrayList<>();
        for(YGOProAPICard prodeckCard : ygoProdeckApiCards)
        {
            cards.add(new YuGiOhCard(
                    prodeckCard.name,
                    prodeckCard.desc,
                    prodeckCard.atk,
                    prodeckCard.def,
                    prodeckCard.imageUrls,
                    prodeckCard.level,
                    prodeckCard.race,
                    prodeckCard.attribute,
                    prodeckCard.type,
                    prodeckCard.frameType,
                    prodeckCard.humanReadableCardType,
                    prodeckCard.archeType,
                    prodeckCard.typeLine,
                    prodeckCard.url));
        }
        return cards;
    }
}
