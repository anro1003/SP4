package DeckBuilder;

import DeckBuilder.Singletons.SceneManager;
import DeckBuilder.Singletons.TCGDataBaseManager;
import DeckBuilder.controllers.LogInController;
import DeckBuilder.enums.CardType;
import api.YuGiOhProDeckAPI;
import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;

import java.io.IOException;

public class DeckBuilderApplication extends Application {
    private static Stage g_primaryStage;
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        DeckBuilderApplication.g_primaryStage = primaryStage;
        primaryStage.setTitle("Deckbuilder");
        primaryStage.show();
        TCGDataBaseManager.singleton.RegisterAPI(CardType.YUGIOH, new YuGiOhProDeckAPI());
        SceneManager.singleton.changeScene("LogInView");
    }

    public static Stage getApplicationStage()
    {
        return DeckBuilderApplication.g_primaryStage;
    }

}
