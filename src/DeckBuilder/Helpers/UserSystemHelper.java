package DeckBuilder.Helpers;

import DeckBuilder.Helpers.CSV.CSVFile;
import DeckBuilder.Helpers.CSV.CSVRow;
import DeckBuilder.Helpers.Hashing.HashResponse;
import DeckBuilder.Helpers.Hashing.UserDTO;
import DeckBuilder.Helpers.Strings.ExtendedStringFeatures;
import DeckBuilder.exceptions.InvalidCSVException;
import DeckBuilder.exceptions.UserSystemException;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;

public class UserSystemHelper {

    public static final String userStorePath = "UserData.csv";
    public static void registerUserToDisk(String username, String password)
    {
        createStoreIfMissing();
        HashResponse passwordHash = hash(password);
        String csvFormat = username+";"+passwordHash.getSalt()+";"+passwordHash.getHash();
        FileIO.writeNewLine(userStorePath,csvFormat);

    }

    /*public static boolean validateUser(String username, String password)
    {
        UserDTO dto = getUserFromDisk(username);
        if(dto == null)
        {
            return false;
        }
        return checkHash(password,dto);

    }*/

    public static boolean validateUser(String username, String password)
    {
        UserDTO dto = getUserFromDisk(username);

        System.out.println("Username entered: " + username);
        System.out.println("User found: " + (dto != null));

        if(dto == null)
        {
            return false;
        }

        boolean result = checkHash(password, dto);

        System.out.println("Password correct: " + result);

        return result;
    }

    private static boolean checkHash(String password, UserDTO dto)
    {
        HashResponse userPasswordHash = hash(password,dto.getBase64Salt());
        if(userPasswordHash == null)
        {
            return false;
        }
        return userPasswordHash.getHash().equals(dto.getBase64Hash());
    }

    private static HashResponse hash(String password, String base64Salt)
    {
        System.out.println("Doing strong hashing... - This may take a second!");
        try {
            //65536 seems to be the minimum safe...
            int keyLength = 128; //In bytes
            int iterationCount = 65536;
            byte[] salt = new byte[16];
            if(base64Salt == null)
            {
                SecureRandom random = new SecureRandom();
                random.nextBytes(salt);
                base64Salt = Base64.getEncoder().encodeToString(salt);
            }
            else
            {
                salt = Base64.getDecoder().decode(base64Salt);
            }

            //PBKDF2
            KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, iterationCount, keyLength);
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            byte[] passwordHash = factory.generateSecret(spec).getEncoded();

            return new HashResponse(Base64.getEncoder().encodeToString(passwordHash),base64Salt);

        }
        catch (NoSuchAlgorithmException e)
        {
            System.err.println("Failed to create password hash - System is missing the PBKDF2WithHmacSHA1 algorithm");
        }
        catch (java.security.spec.InvalidKeySpecException ex)
        {
            System.err.println(ex.getMessage());
            ex.printStackTrace();
        }
        return null;
    }

    private static HashResponse hash(String password)
    {
        return hash(password,null);
    }

    private static UserDTO getUserFromDisk(String username)
    {
        createStoreIfMissing();
        try {
            CSVFile usersCSV = CSVHelper.loadCSVFile(userStorePath);
            ArrayList<CSVRow> rows = usersCSV.getRows();
            for(int i = 0; i < rows.size(); i++)
            {
                if(rows.get(i).getString("username").equals(username))
                {
                    CSVRow row = rows.get(i);
                    return new UserDTO(row.getString("username"),row.getString("hash"),row.getString("salt"));
                }
            }
            return null;
        }
        catch(InvalidCSVException ex)
        {
            System.err.println("User data file: \"" + userStorePath + "\" has been corrupted - Recreating a new userstore...");
            createBackupAndRecreateStore("corrupted."+ java.time.LocalTime.now().toString());
        }
        catch (FileNotFoundException e)
        {
            throw new UserSystemException("The users data file: \"" + userStorePath + "\" was deleted right after it was created... Is Windows Defender okay?\nUser handling will fail!!");
        }
        return null;
    }

    public static boolean hasUser(String username)
    {
        return getUserFromDisk(username) != null;
    }

    public static boolean checkIllegalCharacters(String username)
    {
        char[] illegalCharacters = {';'};
        return ExtendedStringFeatures.containsAny(username, illegalCharacters);
    }
    public static void createBackupAndRecreateStore(String backupName)
    {
        String target = userStorePath+"."+backupName+".old";
        if(FileIO.fileExists(target))
        {
            System.out.println("Target backupname already exists: renaming...");
            target+="."+java.time.LocalTime.now().toString();
        }
        if(!FileIO.moveFile(userStorePath,target))
        {
            System.err.println("Failed to create backup of old user store... Giving up on userstore creation");
            throw new UserSystemException("Userstore could not be loaded or backed up - Assuming write permissions to current directory has been denied..");
        }
        try {
            FileIO.writeData(userStorePath, "username;salt;hash", false);
        }
        catch (IOException e)
        {
            throw new UserSystemException("Failed to create a new userstore IOException: " + e.getCause());
        }
    }

    private static void createStoreIfMissing()
    {
        if(!FileIO.fileExists(userStorePath)) {
            try {
                FileIO.writeData(userStorePath, "username;salt;hash", false);
            } catch (IOException e) {
                throw new UserSystemException("Failed to create UserStore: \"" + userStorePath + "\" User handling will fail!!");
            }
        }
    }
}
