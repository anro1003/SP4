package DeckBuilder.Helpers;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileIO {

    public static String readData(String path) throws FileNotFoundException
    {
        Scanner scanner = new Scanner(new File(path));
        String data = "";
        while(scanner.hasNextLine())
        {
            data += scanner.nextLine()+'\n';
        }
        if(data.isEmpty())
        {
            return "";
        }
        //data = data.substring(0,data.length()-2);
        scanner.close();
        return data;

    }
    public static ArrayList<String> readDataAsLines(String path) throws FileNotFoundException
    {
        Scanner scanner = new Scanner(new File(path));
        ArrayList<String> lines = new ArrayList<>();
        while(scanner.hasNextLine())
        {
            lines.add(scanner.nextLine());
        }
        scanner.close();
        return lines;
    }
    public static void writeData(String path, String data, boolean append) throws IOException {
        FileWriter writer = new FileWriter(path,append);
        if(append)
        {
            writer.append(data);
            writer.close();
            return;
        }
        writer.write(data);
        writer.close();
    }

    public static boolean fileExists(String path)
    {
        return new File(path).exists();
    }

    public static void createFile(String path) throws IOException
    {
        writeData(path,"",false);
    }
    public static boolean moveFile(String fromPath, String pathTo)
    {
        File oldFile = new File(fromPath);
        return oldFile.renameTo(new File(pathTo));
    }

    public static void writeNewLine(String path, String data)
    {
        try {
            String d = FileIO.readData(path);
            if(d.charAt(d.length()-1) != '\n')
            {
                data = '\n'+data;
            }
            FileIO.writeData(path,data,true);
        }
        catch(Exception e)
        {
            e.printStackTrace();
            System.err.println("Failed to write new line to file....");
        }
    }
}
