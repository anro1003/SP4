package DeckBuilder.models;

import DeckBuilder.DTO.User;
import DeckBuilder.Singletons.SceneManager;
import DeckBuilder.Singletons.SessionManager;
import DeckBuilder.controllers.LogInController;


public class LogInModel {
    private LogInController logInController;

    public LogInModel(LogInController loginController){
        this.logInController = loginController;
    }
    public boolean logIn(String username, String password){
        if (username.equals("test") && password.equals("1234")) {

            User user = new User(username);
            SessionManager.singleton.setLoggedinUser(user);

            return true;
        }

        return false;
    }
}
