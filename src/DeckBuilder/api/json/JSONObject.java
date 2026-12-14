package DeckBuilder.api.json;

import java.util.HashMap;
import java.util.Map;

public class JSONObject {
    private Map<String, JSONDataEntry> jsonMap;

    public JSONObject(Map<String,JSONDataEntry> parsedData)
    {
        this.jsonMap = new HashMap<>(parsedData);
    }

    public Object getAtReplaceNullWithEmptyString(String key)
    {
        if(!jsonMap.containsKey(key))
        {
            return "";
        }
        return jsonMap.get(key);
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
