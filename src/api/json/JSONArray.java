package api.json;

import DeckBuilder.exceptions.InvalidJSONException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class JSONArray {

    private ArrayList<JSONDataEntry> dataArrayMap = new ArrayList<>();

    public JSONArray()
    {

    }

    public JSONArray(String jsonData) throws InvalidJSONException
    {
        int pos = 0;
        int nextPos = jsonData.indexOf(',');
        dataArrayMap.addAll(JSONParser.parseLayer(jsonData,true).values());
    }
}
