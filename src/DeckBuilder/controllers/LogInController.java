package DeckBuilder.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.io.IOException;


public class LogInController extends Controller {
    @FXML
    private Label helloWorldLabel;
    @FXML
    private Button testBtn;
    public LogInController() throws IOException {
        String resourcePath = "/ui/LogInView.fxml";
        super (resourcePath);
    }
    @FXML
    private void onLabelClick(ActionEvent event){
        String labelText = ((Label)event.getSource()).getText();
        System.out.println(labelText);
    }
}
