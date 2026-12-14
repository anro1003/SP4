package DeckBuilder.api.json;

import java.util.HashMap;
import java.util.Map;

public class JSONData {
    private Map<String, JSONDataEntry> jsonMap;

    public JSONData(Map<String,JSONDataEntry> parsedData)
    {
        this.jsonMap = new HashMap<>(parsedData);
    }

    public Object getAt(String key)
    {
        if(!jsonMap.containsKey(key))
        {
            return null;
        }
        return jsonMap.get(key);
    }
}
