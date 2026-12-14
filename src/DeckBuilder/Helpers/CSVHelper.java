package DeckBuilder.Helpers;

import DeckBuilder.Helpers.CSV.CSVFile;

import java.io.FileNotFoundException;

public class CSVHelper {
    public static CSVFile loadCSVFile(String path) throws FileNotFoundException
    {
        return loadCSVFile(path, ';');
    }
    public static CSVFile loadCSVFile(String path, char separator) throws FileNotFoundException
    {
        return new CSVFile(FileIO.readData(path));
    }
}
