package DeckBuilder.controllers;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;

public abstract class Controller {
    protected Scene scene;
    public Controller(String resourcePath) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource(resourcePath));
        this.scene = new Scene(root);
    }
}
