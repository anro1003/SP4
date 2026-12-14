package DeckBuilder.Helpers.Hashing;

public class UserDTO {
    private String username;
    private String base64Hash;
    private String base64Salt;

    public UserDTO(String username, String base64Hash, String base64Salt)
    {
        this.username = username;
        this.base64Hash = base64Hash;
        this.base64Salt = base64Salt;
    }

    public String getBase64Hash() {
        return base64Hash;
    }

    public String getUsername() {
        return username;
    }

    public String getBase64Salt() {
       return base64Salt;
    }
}
