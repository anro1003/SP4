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
    public String getName()
    {
        return name;
    }

}
