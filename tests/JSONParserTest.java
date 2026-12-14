import DeckBuilder.api.json.*;
import DeckBuilder.exceptions.InvalidJSONException;

public class JSONParserTest {
    private final String testJsonData = "{" +
            "\"name\":\"Ben\"," +
            "\"arr\":[{\"PersonName\":\"kenneth\",\"properties\":[\"Human\",\"Alive\"]},{\"PersonName\":\"Lars\",\"properties\":[\"Alien\",\"Dead\"]}]" +
            "}";
    public JSONParserTest()
    {

    }

    public void parseTestData()
    {
        parseData(testJsonData);
    }

    public void parseData(String data)
    {
        try {
            JSONData jdata = JSONParser.parseJson(data);
            assert jdata.getAt("name").equals("Ben");
            assert ((JSONDataEntry<JSONArray>)jdata.getAt("arr")).getData().size() == 2;
            JSONDataEntry<JSONObject> arrObj1 = ((JSONDataEntry<JSONArray>)jdata.getAt("arr")).getData().get(0);
            assert ((JSONArray)arrObj1.getData().getAtReplaceNullWithEmptyString("properties")).size() == 2;
            System.out.println("JSON parse test succeeded");
        }
        catch (InvalidJSONException e)
        {
            System.err.println("Failed to parse test json data: " + e.getMessage());
            e.printStackTrace();
        }
    }


}
