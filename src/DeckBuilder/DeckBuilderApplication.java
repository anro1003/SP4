package DeckBuilder;

import DeckBuilder.Singletons.SceneManager;
import DeckBuilder.Singletons.SessionManager;
import DeckBuilder.Singletons.TCGDataBaseManager;
import DeckBuilder.enums.CardType;
import DeckBuilder.api.YuGiOhProDeckAPI;
import javafx.application.Application;
import javafx.stage.Stage;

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
