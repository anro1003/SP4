package DeckBuilder.api.json;

import DeckBuilder.exceptions.InvalidJSONException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AntonsQuickJSONV2 {

    //The idea is to do the findStrings approach again, but this time, never ever ever ever redo it - Just do it once for a whole string
    private String originalJsonString;
    private ArrayList<StringIndexRange> jsonStringIndecies;
    public AntonsQuickJSONV2(String json)
    {
        this.originalJsonString = json;
    }

    public JSONData parseJson(String nameForAnonymousOuterArray) throws InvalidJSONException
    {
        if(this.originalJsonString.charAt(0) == '[')
        {
            this.originalJsonString = "{\""+nameForAnonymousOuterArray+"\":" + this.originalJsonString + "}";
        }
        System.out.println("Loading JSON strings.... Hold on!");
        long timeNow = System.currentTimeMillis();
        this.jsonStringIndecies = findStrings(this.originalJsonString);
        long timeEnd = System.currentTimeMillis();
        System.out.println("String loading took: " + (timeEnd-timeNow) + " Milliseconds");
        return new JSONData(parseLayer(false));

    }

    public Map<String, JSONDataEntry> parseLayer(boolean keyLess) throws InvalidJSONException
    {
        return parseLayer(0,this.originalJsonString.length()-1,keyLess);
    }
    public Map<String, JSONDataEntry> parseLayer(int startPos, int endPos, boolean keyLess) throws InvalidJSONException {
        Map<String, JSONDataEntry> map = new HashMap<>();
        //ArrayList<JSONDataEntry> layer = new ArrayList<>();
        //String trimmedJson = json.trim().substring(1, json.length() - 1); //remove the starting and ending brackets
        //String trimmedJson = json.trim();
        int pos = startPos;
        int c = 0;
        while (true) //Nice and infinite processing :D
        {
            //Locate key
            int keyEnd = pos;
            String key = "" + c;
            if (!keyLess) {
                int keyStart = this.originalJsonString.indexOf('"', pos) + 1;
                keyEnd = this.originalJsonString.indexOf(':', keyStart);
                key = this.originalJsonString.substring(keyStart, keyEnd - 1);
            }

            //Locate value (Much much harder - Especially if array...)
            int valueStart = keyEnd + 1;
            while (this.originalJsonString.charAt(valueStart) == ' ') {
                valueStart++;
            }
            if (!keyLess) {
                if (valueStart >= this.originalJsonString.length() || valueStart > endPos) {
                    throw new RuntimeException("Value of key: " + key + " is not valid JSON (Out of bounds Error)");
                }
            }

            switch (this.originalJsonString.charAt(valueStart)) {
                case '{': //Object

                    int objectEnd = performDeepBracketSearch(valueStart, endPos, '{', '}');
                    map.put(key, new JSONDataEntry<JSONObject>(key, new JSONObject(parseLayer(valueStart, objectEnd + 1, false))));
                    pos = objectEnd + 1;
                    break;
                case '[': //Array
                    //God...
                    int arrayEnd = performDeepBracketSearch(valueStart, endPos,'[', ']');

                    map.put(key, new JSONDataEntry<JSONArray_V2>(key, new JSONArray_V2(this.parseLayer(valueStart, arrayEnd+1,true))));
                    pos = arrayEnd + 1;
                    break;
                case '"': //String
                    int valueEnd = -1;
                    valueEnd = this.originalJsonString.indexOf('"', valueStart + 1);
                    if (valueEnd > 0) {
                        //Avoid escaped qoutes
                        while (this.originalJsonString.charAt(valueEnd - 1) == '\\' && valueEnd-1 >= valueStart) {
                            //DEBUG
                            String d = this.originalJsonString.substring(valueStart, valueEnd);
                            valueEnd = this.originalJsonString.indexOf('"', valueEnd + 1);
                            if (valueEnd < 0 || valueEnd > endPos) {
                                throw new InvalidJSONException("Quotes not closed - Invalid JSON");
                            }
                        }
                    }
                    String stringValue = this.originalJsonString.substring(valueStart + 1, valueEnd);
                    map.put(key, new JSONDataEntry<String>(key, stringValue));
                    pos = valueEnd + 1;
                    break;
                default: //Some sort of number ....... or null... as a string... without qoutes....
                    int valEnd = (min3OnlyPositiveNumbers(this.originalJsonString.indexOf(',', valueStart), this.originalJsonString.indexOf('}', valueStart), this.originalJsonString.indexOf(']', valueStart)));
                    if(valEnd > endPos)
                    {
                        throw new InvalidJSONException("Number parsing failed....");
                    }
                    String numberValue = this.originalJsonString.substring(valueStart, valEnd);
                    if (numberValue.indexOf('.') != -1) {
                        double parsedDoubleValue = Double.parseDouble(numberValue);
                        map.put(key, new JSONDataEntry<Double>(key, parsedDoubleValue));
                        pos = valEnd;
                        break;
                    }
                    if (numberValue.equals("null")) {
                        map.put(key, new JSONDataEntry<String>(key, "null"));
                        pos = valEnd;
                        break;
                    }
                    int parsedIntValue = Integer.parseInt(numberValue);
                    map.put(key, new JSONDataEntry<Integer>(key, parsedIntValue));
                    pos = valEnd;
                    break;
            }
            int nextPos = this.originalJsonString.indexOf(',', pos);
            c++;
            if (nextPos == -1 || nextPos >= endPos) {
                //No more data in this layer..
                return map;
            }


        }
    }

    private int performDeepBracketSearch(int startPos, int endPos, char charOpen, char charClosed) throws InvalidJSONException
    {
        //So....... a lot of strings contains {{}} and sometimes just {{ or }}.... WHY?!..
        //But we have to handle that if they're inside of a string, we need to ignore them... otherwise we will get the wrong parsing...
        //This goes for any symbols... {,{, , ] ,} and so on...
        int openBefore = 0;
        int checkPos = startPos;
        int nextClosed = -1;

        //ArrayList<StringIndexRange> stringRangesArr = findStrings(json);
        //StringIndexRangeMapper stringRanges = new StringIndexRangeMapper(stringRangesArr);

        while(true)
        {
            if(openBefore == 0 && (nextClosed != -1 || nextClosed >= endPos))
            {
                return nextClosed;
            }
            int nextOpen = this.originalJsonString.indexOf(charOpen, checkPos);
            nextClosed = this.originalJsonString.indexOf(charClosed, checkPos);



            if((nextClosed == -1 || nextClosed > endPos))
            {
                throw new InvalidJSONException("Array never closed (no closing brackets)");
            }

            //Avoid counting -1 on nextOpen, given that -1 is the indicator for notFound
            boolean isNextOpen = ((nextOpen < 0 ? Integer.MAX_VALUE : nextOpen) < nextClosed);
            //if(!stringRanges.inRange(isNextOpen ? nextOpen : nextClosed))
            if(!inString((isNextOpen ? nextOpen : nextClosed)))
            {
                if (isNextOpen) {
                    openBefore++;
                } else {
                    openBefore--;
                }
            }


            checkPos = (isNextOpen ? nextOpen : nextClosed)+1;

        }
    }
    private boolean inString(int index)
    {
        //These two will **ONLY** work if we are doing it in a sorted order...
        //They do make the code just a tiny bit faster by exiting a little earlier...
        //I could make an indexer....... That might be smart....
        boolean reachedLargerThanEnd = false;
        boolean reachedSmallerThanStart = false;

        //basically a dumb binary search, but instead of actually searching by halves, we just guess at it's aporximate position and just...
        //Increment or decrement

        double percentage = ((double)index/this.jsonStringIndecies.getLast().getEnd());
        if(percentage > 1.0d)
        {
            //Our index is greater than the biggest index in the entire array, so it can't be in a string
            return false;
        }
        int start = 0;
        boolean lookForward = false;
        int guessedPlacementInArray = (int)Math.floor((double)this.jsonStringIndecies.size()*percentage);//(int)Math.floor((double)ranges.size()/2);

        if(this.jsonStringIndecies.get(guessedPlacementInArray).inRange(index))
        {
            return true;
        }

        if(this.jsonStringIndecies.get(guessedPlacementInArray).getEnd() <= index)
        {
            lookForward = true;
        }

        if(!lookForward)
        {
            //We do it in reverse
            for(int i = guessedPlacementInArray; i >= 0; i--)
            {
                StringIndexRange range = this.jsonStringIndecies.get(i);
                if (range.getEnd() < index) {
                    reachedLargerThanEnd = true;
                }
                if (range.getStart() > index) {
                    reachedSmallerThanStart = true;
                }
                if (range.inRange(index)) {
                    return true;
                }

                if (reachedLargerThanEnd) {
                    return false;
                }
            }
        }
        else {

            for (int i = guessedPlacementInArray; i < this.jsonStringIndecies.size(); i++) {
                StringIndexRange range = this.jsonStringIndecies.get(i);
                if (range.getEnd() < index) {
                    reachedLargerThanEnd = true;
                }
                if (range.getStart() > index) {
                    reachedSmallerThanStart = true;
                }

                if (range.inRange(index)) {
                    return true;
                }

                if (reachedSmallerThanStart) {
                    return false;
                }
            }
        }
        return false;
    }

    public static ArrayList<StringIndexRange> findStrings(String json)
    {
        //THIS IS THE ABSOLUTELY WORST WAY TO DO THIS - RUNNING THIS FUNCTION SLOWS THE CODE TO A CRAWL
        //A smart person would "eat"/"consume" the json string from start to finish and thereby eliminate this nonsense....
        //But I took a layer-by-layer approch, which was the worst decision made in this whole project, but I don't have time to fix that now...
        //But it's a big TO-FIX for version 2..... - Now fixed :) (Still slow, just only run once :D)
        ArrayList<StringIndexRange> ranges = new ArrayList<>();

        int pos = json.indexOf('"');

        while(true)
        {
            int posNext = json.indexOf('"',pos+1);
            if(posNext == -1)
            {
                return ranges;
            }
            if(posNext > 0)
            {
                while(json.charAt(posNext-1) == '\\')
                {
                    posNext = json.indexOf('"',posNext+1);
                }
            }

            ranges.add(new StringIndexRange(pos,posNext));
            pos = posNext+1;
            pos = json.indexOf('"',pos);
            if(pos == -1)
            {
                return ranges;
            }
            if(pos > 0)
            {
                while(json.charAt(posNext-1) == '\\')
                {
                    pos = json.indexOf('"',pos+1);
                }
            }

        }

    }

    private static int min3OnlyPositiveNumbers(int a, int b, int c)
    {

        int min = Math.min( (a < 0 ? Integer.MAX_VALUE : a) , (b < 0 ? Integer.MAX_VALUE : b));
        return Math.min(min, (c < 0 ? Integer.MAX_VALUE : c));
    }
}
