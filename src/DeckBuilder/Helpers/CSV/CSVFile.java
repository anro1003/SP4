package DeckBuilder.Helpers.CSV;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CSVFile {

    private ArrayList<CSVRow> csvData = new ArrayList<>();
    public CSVFile(String data)
    {
        parseCSV(data, ';');
    }
    public CSVFile(String data, char separator)
    {
        parseCSV(data, separator);
    }

    private void parseCSV(String data, char separator)
    {
        //Anro1003: I swear to god, the fact that I keep being the one doing parser code, means we will have the slowest project on earth.....
        String[] lines = data.split("\\R");
        ArrayList<String> headers = new ArrayList<>();
        Map<String, String> dataMap = new HashMap<>();
        for(int i = 0; i < lines.length; i++)
        {
            String[] dataPoints = lines[i].split(""+separator);
            if(i == 0)
            {
                for(String dp : dataPoints)
                {
                    headers.add(dp);
                    dataMap.put(dp,null);
                }
                continue;
            }

            for(int u = 0; u < dataPoints.length; u++)
            {
                dataMap.put(headers.get(u),dataPoints[u]);
            }
            csvData.add(new CSVRow(dataMap));

        }
    }

    public ArrayList<CSVRow> getRows()
    {
        return csvData;
    }
}
