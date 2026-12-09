package DeckBuilder.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;

public abstract class Controller {
    protected Scene scene;
    private String fxmlPath;
    public Controller(String resourcePath)
    {
        this.fxmlPath = resourcePath;
    }
    public Scene getScene()
    {
        return this.scene;
    }
    public String getFxmlPath()
    {
        return this.fxmlPath;
    }
}
