package DeckBuilder.controllers;

import DeckBuilder.controllers.Controller;
import DeckBuilder.Singletons.SceneManager;
import DeckBuilder.Singletons.SessionManager;
import DeckBuilder.models.LogInModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;


public class LogInController extends Controller {
    public LogInController() {
        super("/ui/LogInView.fxml");
    }

    @FXML
    private TextField visiblePasswordTextField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Button togglePasswordButton;
    @FXML
    private Button logInButton;
    @FXML
    private Hyperlink forgotPasswordHyperlink;
    @FXML
    private Hyperlink createAccountHyperlink;
    @FXML
    private TextField usernameTextField;

    private LogInModel logInModel = new LogInModel(this);

    @FXML
    private void togglePasswordVisibility(ActionEvent actionEvent) {
        if (passwordField.isVisible()) {
            visiblePasswordTextField.setText(passwordField.getText());
            passwordField.setVisible(false);
            passwordField.setManaged(false);
            visiblePasswordTextField.setVisible(true);
            visiblePasswordTextField.setManaged(true);
        } else {
            passwordField.setText(visiblePasswordTextField.getText());
            visiblePasswordTextField.setVisible(false);
            visiblePasswordTextField.setManaged(false);
            passwordField.setVisible(true);
            passwordField.setManaged(true);
        }
    }

    @FXML
    private void handleLogin(ActionEvent actionEvent) {
        String username = usernameTextField.getText();
        String password = passwordField.isVisible() ? passwordField.getText() : visiblePasswordTextField.getText();

        if (username.isBlank() || password.isBlank()) {
            showError("Please enter username and password");
            return;
        }

        boolean success = logInModel.logIn(username,password);

        if (success) {
            System.out.println("Login successful");
            SceneManager.singleton.changeScene("GameView");

        } else {
            showError("Invalid username or password");
        }

    }

    @FXML
    public void handleForgotPassword(ActionEvent actionEvent) {
    }

    @FXML
    public void handleCreateAccount(ActionEvent actionEvent) {
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Login Error");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}


