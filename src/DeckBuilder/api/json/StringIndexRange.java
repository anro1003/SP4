package DeckBuilder.api.json;

public class StringIndexRange {
    private int start;
    private int end;

    public StringIndexRange(int start, int end)
    {
        this.start = start;
        this.end = end;
    }

    public boolean inRange(int index)
    {
        return ((index >= start) && (index <= end));
    }
    public int getStart()
    {
        return start;
    }

    public int getEnd()
    {
        return end;
    }
}
