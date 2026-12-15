package DeckBuilder.api.json;

import java.util.ArrayList;
import java.util.Map;

public class JSONArray {

    private ArrayList<JSONDataEntry> dataArray = new ArrayList<>();

    public JSONArray()
    {

    }
    public JSONArray(Map<String,JSONDataEntry> data)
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
