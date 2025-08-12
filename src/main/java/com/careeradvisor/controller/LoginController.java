
package com.careeradvisor.controller;
import com.careeradvisor.dao.UserDao; import com.careeradvisor.model.User;
import javafx.fxml.FXML; import javafx.fxml.FXMLLoader; import javafx.scene.Parent; import javafx.scene.Scene; import javafx.scene.control.*;
import javafx.stage.Stage;
public class LoginController {
    @FXML private TextField usernameField; @FXML private PasswordField passwordField; @FXML private Label statusLabel;
    private UserDao dao = new UserDao();
    @FXML private void onLogin() {
        try {
            User u = dao.authenticate(usernameField.getText(), passwordField.getText());
            if (u!=null) {
                Stage stage = (Stage) usernameField.getScene().getWindow();
                Parent root;
                if ("admin".equals(u.getRole())) root = FXMLLoader.load(getClass().getResource("/fxml/admin.fxml"));
                else root = FXMLLoader.load(getClass().getResource("/fxml/student.fxml"));
                stage.setScene(new Scene(root));
            } else statusLabel.setText("Invalid credentials");
        } catch (Exception e) { e.printStackTrace(); statusLabel.setText("Error"); }
    }
}
