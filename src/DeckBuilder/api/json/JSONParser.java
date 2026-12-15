package DeckBuilder.api.json;

import DeckBuilder.exceptions.InvalidJSONException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class JSONParser {
    // I cannot belive this isn't built in..... Wow... I'm on overtime now TwT

    public static JSONData parseJson(String json, String nameForAnonymousOuterArray) throws InvalidJSONException
    {
        if(json.charAt(0) == '[')
        {
            json = "{\""+nameForAnonymousOuterArray+"\":" + json + "}";
        }
        return new JSONData(parseLayer(json,false));

    }

    public static JSONData parseJson(String json) throws InvalidJSONException
    {
        if(json.charAt(0) == '[')
        {
            return new JSONData(parseLayer(json,true));
        }
         return new JSONData(parseLayer(json,false));

    }
    public static Map<String, JSONDataEntry> parseLayer(String json, boolean keyLess) throws InvalidJSONException
    {
        Map<String, JSONDataEntry> map = new HashMap<>();
        //ArrayList<JSONDataEntry> layer = new ArrayList<>();
        //String trimmedJson = json.trim().substring(1, json.length() - 1); //remove the starting and ending brackets
        String trimmedJson = json.trim();
        int pos = 0;
        int c = 0;
        while(true) //Nice and infinite processing :D
        {
            //Locate key
            int keyEnd = pos;
            String key = ""+c;
            if(!keyLess)
            {
                int keyStart = trimmedJson.indexOf('"',pos)+1;
                keyEnd = trimmedJson.indexOf(':',keyStart);
                key = trimmedJson.substring(keyStart, keyEnd-1);
            }

            //Locate value (Much much harder - Especially if array...)
            int valueStart = keyEnd+1;
            while(trimmedJson.charAt(valueStart) == ' ')
            {
                valueStart++;
            }
            if(!keyLess)
            {
                if (valueStart >= trimmedJson.length()) {
                    throw new RuntimeException("Value of key: " + key + " is not valid JSON (Out of bounds Error)");
                }
            }

            switch(trimmedJson.charAt(valueStart))
            {
                case '{': //Object

                    int objectEnd = performDeepBracketSearch(trimmedJson,valueStart,'{','}');
                    map.put(key,new JSONDataEntry<JSONObject>(key,new JSONObject(parseLayer(trimmedJson.substring(valueStart,objectEnd+1),false))));
                    pos = objectEnd+1;
                    break;
                case '[': //Array
                    //God...
                    int arrayEnd = performDeepBracketSearch(trimmedJson,valueStart,'[',']');

                    String value = trimmedJson.substring(valueStart,arrayEnd+1);
                    map.put(key,new JSONDataEntry<JSONArray>(key, new JSONArray(value)));
                    pos = arrayEnd+1;
                    break;
                case '"': //String
                    int valueEnd = -1;
                    valueEnd = trimmedJson.indexOf('"',valueStart+1);
                    if(valueEnd > 0)
                    {
                        //Avoid escaped qoutes
                        while(trimmedJson.charAt(valueEnd-1) == '\\')
                        {
                            //DEBUG
                            String d = trimmedJson.substring(valueStart,valueEnd);
                            valueEnd = trimmedJson.indexOf('"',valueEnd+1);
                            if(valueEnd < 0)
                            {
                                throw new InvalidJSONException("Quotes not closed - Invalid JSON");
                            }
                        }
                    }
                    String stringValue = trimmedJson.substring(valueStart+1, valueEnd);
                    map.put(key,new JSONDataEntry<String>(key,stringValue));
                    pos = valueEnd+1;
                    break;
                default: //Some sort of number ....... or null... as a string... without qoutes....
                    int valEnd = (min3OnlyPositiveNumbers(trimmedJson.indexOf(',', valueStart), trimmedJson.indexOf('}', valueStart), trimmedJson.indexOf(']',valueStart)));
                    String numberValue = trimmedJson.substring(valueStart, valEnd);
                    if(numberValue.indexOf('.') != -1)
                    {
                        double parsedDoubleValue = Double.parseDouble(numberValue);
                        map.put(key,new JSONDataEntry<Double>(key,parsedDoubleValue));
                        pos = valEnd;
                        break;
                    }
                    if(numberValue.equals("null"))
                    {
                        map.put(key,new JSONDataEntry<String>(key,"null"));
                        pos = valEnd;
                        break;
                    }
                    int parsedIntValue = Integer.parseInt(numberValue);
                    map.put(key,new JSONDataEntry<Integer>(key,parsedIntValue));
                    pos = valEnd;
                    break;
            }
            int nextPos = trimmedJson.indexOf(',',pos);
            c++;
            if(nextPos == -1)
            {
                //No more data in this layer..
                return map;
            }


        }

    }
    public static <T>T ParseJsonArray(String json)
    {
        return null;
    }

    private static int min3OnlyPositiveNumbers(int a, int b, int c)
    {

        int min = Math.min( (a < 0 ? Integer.MAX_VALUE : a) , (b < 0 ? Integer.MAX_VALUE : b));
        return Math.min(min, (c < 0 ? Integer.MAX_VALUE : c));
    }

    private static ArrayList<StringIndexRange> findStrings(String json)
    {
        //THIS IS THE ABSOLUTELY WORST WAY TO DO THIS - RUNNING THIS FUNCTION SLOWS THE CODE TO A CRAWL
        //A smart person would "eat"/"consume" the json string from start to finish and thereby eliminate this nonsense....
        //But I took a layer-by-layer approch, which was the worst decision made in this whole project, but I don't have time to fix that now...
        //But it's a big TO-FIX for version 2.....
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

    private static boolean inString(int index, ArrayList<StringIndexRange> ranges)
    {
        //These two will **ONLY** work if we are doing it in a sorted order...
        //They do make the code just a tiny bit faster by exiting a little earlier...
        //I could make an indexer....... That might be smart....
        boolean reachedLargerThanEnd = false;
        boolean reachedSmallerThanStart = false;

        //basically a dumb binary search, but instead of actually searching by halves, we just guess at it's aporximate position and just...
        //Increment or decrement

        double percentage = ((double)index/ranges.getLast().getEnd());
        if(percentage > 1.0d)
        {
            //Our index is greater than the biggest index in the entire array, so it can't be in a string
            return false;
        }
        int start = 0;
        boolean lookForward = false;
        int guessedPlacementInArray = (int)Math.floor((double)ranges.size()*percentage);//(int)Math.floor((double)ranges.size()/2);

        if(ranges.get(guessedPlacementInArray).inRange(index))
        {
            return true;
        }

        if(ranges.get(guessedPlacementInArray).getEnd() <= index)
        {
            lookForward = true;
        }

        if(!lookForward)
        {
            //We do it in reverse
            for(int i = guessedPlacementInArray; i >= 0; i--)
            {
                StringIndexRange range = ranges.get(i);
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

            for (int i = guessedPlacementInArray; i < ranges.size(); i++) {
                StringIndexRange range = ranges.get(i);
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
    private static int performDeepBracketSearch(String json, int startPos, char charOpen, char charClosed) throws InvalidJSONException
    {
        //So....... a lot of strings contains {{}} and sometimes just {{ or }}.... WHY?!..
        //But we have to handle that if they're inside of a string, we need to ignore them... otherwise we will get the wrong parsing...
        //This goes for any symbols... {,{, , ] ,} and so on...
        int openBefore = 0;
        int checkPos = startPos;
        int nextClosed = -1;

        ArrayList<StringIndexRange> stringRangesArr = findStrings(json);
        //StringIndexRangeMapper stringRanges = new StringIndexRangeMapper(stringRangesArr);

        while(true)
        {
            if(openBefore == 0 && nextClosed != -1)
            {
                return nextClosed;
            }
            int nextOpen = json.indexOf(charOpen, checkPos);
            nextClosed = json.indexOf(charClosed, checkPos);



            if(nextClosed == -1)
            {
                throw new InvalidJSONException("Array never closed (no closing brackets)");
            }

            //Avoid counting -1 on nextOpen, given that -1 is the indicator for notFound
            boolean isNextOpen = ((nextOpen < 0 ? Integer.MAX_VALUE : nextOpen) < nextClosed);
            //if(!stringRanges.inRange(isNextOpen ? nextOpen : nextClosed))
            if(!inString((isNextOpen ? nextOpen : nextClosed),stringRangesArr))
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
}
