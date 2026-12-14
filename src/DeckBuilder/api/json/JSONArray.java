package DeckBuilder.api.json;

import DeckBuilder.exceptions.InvalidJSONException;

import java.util.ArrayList;

public class JSONArray {

    private ArrayList<JSONDataEntry> dataArray = new ArrayList<>();

    public JSONArray()
    {

    }

    public JSONArray(String jsonData) throws InvalidJSONException
    {
        dataArray.addAll(JSONParser.parseLayer(jsonData,true).values());
    }
    public JSONDataEntry get(int index)
    {
        return dataArray.get(index);
    }
    public int size()
    {
        return dataArray.size();
    }
}
