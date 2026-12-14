package DeckBuilder.Helpers.CSV;

import DeckBuilder.exceptions.InvalidCSVDataCastException;

import java.util.HashMap;
import java.util.Map;

public class CSVRow {
    Map<String,String> rowData = new HashMap<>();

    public CSVRow(Map<String, String> data)
    {
        rowData.putAll(data);
    }

    public int getInt(String column)
    {
        try {
            return Integer.parseInt(rowData.get(column));
        }
        catch (NumberFormatException e)
        {
            throw new InvalidCSVDataCastException("Couldn't cast CSV data: \"" + rowData.get(column) + "\" to Integer..." );
        }
    }

    public String getString(String column)
    {
        return rowData.get(column);
    }

    public double getDouble(String column)
    {
        try {
            return Double.parseDouble(rowData.get(column));
        }
        catch (NumberFormatException e)
        {
            throw new InvalidCSVDataCastException("Couldn't cast CSV data: \"" + rowData.get(column) + "\" to Double..." );
        }
    }


}
