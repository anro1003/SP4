package DeckBuilder.Singletons;

import DeckBuilder.DTO.User;

public class SessionManager {

    public static final SessionManager singleton = new SessionManager();
    private User loggedInUser;
    private String selectedTCG;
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
