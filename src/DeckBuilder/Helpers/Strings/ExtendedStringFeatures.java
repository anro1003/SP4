package DeckBuilder.Helpers.Strings;

public class ExtendedStringFeatures {

    public static boolean containsAny(String string, char[] chars)
    {
        for(char c : chars)
        {
            if(string.contains(""+c))
            {
                return true;
            }
        }
        return false;
    }

    public static boolean containsAny(String string, String[] strings)
    {
        for(String s : strings)
        {
            if(string.contains(s))
            {
                return true;
            }
        }
        return false;
    }

}
