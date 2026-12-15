package DeckBuilder.Singletons;

import DeckBuilder.DeckBuilderApplication;
import DeckBuilder.controllers.Controller;
import DeckBuilder.exceptions.UINotFoundException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;
import java.util.HashMap;

public class SceneManager {

    public static final SceneManager singleton = new SceneManager();
    private static final String fxmlDir = "/ui/";
    private SceneManager()
    {

    }

    public Controller changeScene(String fxmlName) throws UINotFoundException {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(SceneManager.fxmlDir + fxmlName + ".fxml"));
            Parent root = loader.load();
            Controller controller = loader.getController();

            DeckBuilderApplication.getApplicationStage().setScene(new Scene(root));

            return controller;
        } catch (IOException e) {
            throw new UINotFoundException("Failed to load: " + SceneManager.fxmlDir + fxmlName + ".fxml");
        }
    }
}
