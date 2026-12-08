package DeckBuilder;

import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;

import java.io.IOException;

public class DeckBuilderApplication extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        primaryStage.setTitle("Deckbuilder");
        Parent root = FXMLLoader.load(getClass().getResource("/ui/LogInView.fxml"));
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

}
