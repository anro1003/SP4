import DeckBuilder.DTO.YuGiOhCard;
import DeckBuilder.Helpers.FileIO;
import DeckBuilder.api.json.*;
import DeckBuilder.exceptions.InvalidJSONException;

import java.util.ArrayList;
import java.util.Arrays;

public class JSONParserTest {
    private final String testJsonData = "{" +
            "\"name\":\"Ben\"," +
            "\"arr\":[{\"PersonName\":\"kenneth\",\"properties\":[\"Human\",\"Alive\"]},{\"PersonName\":\"Lars\",\"properties\":[\"Alien\",\"Dead\"]}]" +
            "}";
    public JSONParserTest()
    {

    }

    public void antonJsonV2Test()
    {
        QuickJson parser = new QuickJson(testJsonData);
        try {
            System.out.println(parser.parseJson("data"));
            if(FileIO.fileExists("ygoCache.json"))
            {
                parser = new QuickJson(FileIO.readData("ygoCache.json"));
                long timeNow = System.currentTimeMillis();
                JSONData d = parser.parseJson("cards");
                long timeEnd = System.currentTimeMillis();

                System.out.println("Parsing cached data took: " + (timeEnd-timeNow)/1000 + " seconds");
                System.out.println("Plz be fast TwT");

            }
        }
        catch(Exception e)
        {
            System.err.println(e);
            e.printStackTrace();
        }
    }

    public void createJsonTest()
    {
        YuGiOhCard[] objs = {new YuGiOhCard("TestCard","Some Description",200,600, new ArrayList<>(Arrays.stream(new String[]{"new url.exe"}).toList()),5,"Spell","FAKE","Unlikely","Illegal",null,null,"Dragon/Dragon/Fish","Yes.org"),new YuGiOhCard("TestCard - but shiny","Some Description",200,600, new ArrayList<>(Arrays.stream(new String[]{"new url.exe"}).toList()),5,"Spell","Kinda real ngl","Unlikely","Illegal",null,null,"Dragon/Dragon/Fish","Yes.org")};
        String json = JSONEncoder.toJson(objs);
        System.out.println(json);
    }

    public void parseTestData()
    {
        parseData(testJsonData);
    }

    public void parseData(String data)
    {
        try {
            QuickJson qJson = new QuickJson(data);
            JSONData jdata = qJson.parseJson(data);
            assert jdata.getAt("name").equals("Ben");
            assert ((JSONDataEntry<JSONArray>)jdata.getAt("arr")).getData().size() == 2;
            JSONDataEntry<JSONObject> arrObj1 = ((JSONDataEntry<JSONArray>)jdata.getAt("arr")).getData().get(0);
            //assert ((JSONArray)arrObj1.getData().getAt("properties")).size() == 2;
            System.out.println("JSON parse test succeeded");
        }
        catch (InvalidJSONException e)
        {
            System.err.println("Failed to parse test json data: " + e.getMessage());
            e.printStackTrace();
        }
    }


}
