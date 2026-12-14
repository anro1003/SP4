package DeckBuilder.Singletons;

import DeckBuilder.DTO.User;
import DeckBuilder.Helpers.UserSystemHelper;

public class SessionManager {

    public static final SessionManager singleton = new SessionManager();
    private User loggedInUser;
    private String selectedTCG;
    private SessionManager()
    {

    }

    public boolean registerUser(String username, String password)
    {
        if(UserSystemHelper.checkIllegalCharacters(username))
        {
            return false;
        }
        if(UserSystemHelper.hasUser(username))
        {
            return false;
        }
        UserSystemHelper.registerUserToDisk(username,password);
        return true;
    }

    public boolean logIn(String username, String password)
    {
        User user = new User(username);
        if(UserSystemHelper.validateUser(username,password))
        {
            loggedInUser = user;
            return true;
        }
        return false;
    }

    public User getUser()
    {
        return this.loggedInUser;
    }

    public void setSelectedTCG(String tcg) {
        this.selectedTCG = tcg;
    }

    public String getSelectedTCG(){
        return selectedTCG;
    }

    public void logout() {
        this.loggedInUser = null;
        this.selectedTCG = null;
    }
}
