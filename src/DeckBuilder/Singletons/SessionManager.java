package DeckBuilder.Singletons;

import DeckBuilder.DTO.User;

public class SessionManager {

    public static final SessionManager singleton = new SessionManager();
    private User loggedInUser;
    private SessionManager()
    {

    }

    public void setLoggedinUser(User user)
    {
        this.loggedInUser = user;
    }
    public User getUser()
    {
        return this.loggedInUser;
    }
}
