package DeckBuilder.Helpers.Hashing;

public class HashResponse {
    private String base64Hash;
    private String base64Salt;

    public HashResponse(String hash, String salt)
    {
        this.base64Hash = hash;
        this.base64Salt = salt;
    }

    public String getHash()
    {
        return base64Hash;
    }

    public String getSalt()
    {
        return base64Salt;
    }
}
