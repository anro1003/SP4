package DeckBuilder.api.json;

import DeckBuilder.exceptions.InvalidJSONException;

import java.util.ArrayList;
import java.util.Map;

public class JSONArray_V2 {

    private ArrayList<JSONDataEntry> dataArray = new ArrayList<>();

    public JSONArray_V2()
    {

    }

    public JSONArray_V2(String jsonData) throws InvalidJSONException
    {
        dataArray.addAll(JSONParser.parseLayer(jsonData,true).values());
    }
    public JSONArray_V2(Map<String,JSONDataEntry> data)
    {
        dataArray.addAll(data.values());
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
