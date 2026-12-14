package DeckBuilder.api.json;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class StringIndexRangeMapper {

    private ArrayList<StringIndexRange> ranges;
    private Map<Integer,StringIndexRange> indexMap = new HashMap<>();
    public StringIndexRangeMapper(ArrayList<StringIndexRange> ranges)
    {
        this.ranges = ranges;
        for(int i = 0; i < ranges.size(); i++)
        {
            StringIndexRange r = ranges.get(i);
            indexMap.put(r.getStart(),r);
        }
    }

    public boolean inRange(int index)
    {
        StringIndexRange range =  indexMap.get(index);
        if(range == null)
        {
            return false;
        }
        return range.inRange(index);
    }
}
