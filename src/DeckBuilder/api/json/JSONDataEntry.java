package DeckBuilder.api.json;

public class JSONDataEntry<T> {

    private T data = null;
    private String name;

    public JSONDataEntry(String name, T data)
    {
        this.data = data;
        this.name = name;
    }

    public T getData()
    {
        return data;
    }
    public int getInt()
    {
        if (data == null)
        {
            return -1;
        }

        if (data instanceof Integer)
        {
            return (Integer)data;
        }

        if (data instanceof String)
        {
            try
            {
                return Integer.parseInt((String)data);
            }
            catch (NumberFormatException e)
            {
                return -1;
            }
        }

        return -1;
    }
    public double getDouble()
    {
        if(data == null)
        {
            return -1;
        }
        return (Double)data;
    }
    public String getString()
    {
        return (String)data;
    }
    public String getName()
    {
        return name;
    }
    public String getArrayOfStringsOrStringAsString()
    {
        String out = "";
        if(data.getClass() == String.class)
        {
            return (String)data;
        }
        if(data.getClass() == JSONArray.class)
        {
            for(int i = 0; i < ((JSONArray)data).size(); i++)
            {
                out+=((JSONArray)data).get(i).getString();
                if(i < ((JSONArray)data).size()-1)
                {
                    out+='/';
                }
            }
            return out;
        }
        return (String)data;
    }

}
