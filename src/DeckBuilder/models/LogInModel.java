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
    public boolean logIn(String username, String password) {
        return SessionManager.singleton.logIn(username, password);
    }
    public boolean registerUser(String username, String password)
    {
        return SessionManager.singleton.registerUser(username, password);
    }
}
