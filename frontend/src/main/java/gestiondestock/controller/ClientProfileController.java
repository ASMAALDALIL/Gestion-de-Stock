package gestiondestock.controller;

import gestiondestock.model.ClientProfileModel;
import gestiondestock.model.Session;
import gestiondestock.service.ClientProfileService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ClientProfileController {

    private static final Logger LOGGER = Logger.getLogger(ClientProfileController.class.getName());

    @FXML
    private Label lblUsername;
    @FXML
    private Label lblRole;
    @FXML
    private Label lblNom;
    @FXML
    private Label lblPrenom;
    @FXML
    private Label lblTelephone;
    @FXML
    private Label lblAdresse;
    @FXML
    private Label lblAvatar;

    @FXML
    private Button btnEditProfile;
    @FXML
    private Button btnChangePassword;
    @FXML
    private Button btnBack;

    private final ClientProfileService clientProfileService = new ClientProfileService();

    private ClientProfileModel currentProfile;

    // ================= INITIALISATION =================

    @FXML
    public void initialize() {
        loadProfile();

        String username = Session.get().getUsername();
        if (username != null && !username.isEmpty() && lblAvatar != null) {
            lblAvatar.setText(username.substring(0, 1).toUpperCase());
        }
    }

    // ================= LOAD PROFILE =================

    private void loadProfile() {
        try {
            currentProfile = clientProfileService.getMyProfile();

            if (lblUsername != null)
                lblUsername.setText(currentProfile.getUsername());
            if (lblRole != null)
                lblRole.setText("CLIENT");
            if (lblNom != null)
                lblNom.setText(
                        currentProfile.getNom() != null ? currentProfile.getNom() : "Non disponible");
            if (lblPrenom != null)
                lblPrenom.setText(
                        currentProfile.getPrenom() != null ? currentProfile.getPrenom() : "Non disponible");
            if (lblTelephone != null)
                lblTelephone.setText(
                        currentProfile.getTelephone() != null ? currentProfile.getTelephone() : "Non disponible");
            if (lblAdresse != null)
                lblAdresse.setText(
                        currentProfile.getAdresse() != null ? currentProfile.getAdresse() : "Non définie");

        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Erreur chargement profil client", ex);
            showAlert(Alert.AlertType.ERROR,
                    "Erreur", "Impossible de charger le profil : " + ex.getMessage());
        }
    }

    // ================= EDIT PROFILE =================

    @FXML
    private void handleEditProfile() {
        Dialog<ClientProfileModel> dialog = createEditProfileDialog();
        Optional<ClientProfileModel> result = dialog.showAndWait();

        result.ifPresent(profile -> {
            try {
                ClientProfileModel updated = clientProfileService.updateProfile(profile);
                currentProfile = updated;
                showAlert(Alert.AlertType.INFORMATION,
                        "Succès", "Profil mis à jour avec succès");
                loadProfile();
            } catch (Exception ex) {
                LOGGER.log(Level.SEVERE, "Erreur mise à jour profil client", ex);
                showAlert(Alert.AlertType.ERROR,
                        "Erreur", "Impossible de mettre à jour le profil : " + ex.getMessage());
            }
        });
    }

    private Dialog<ClientProfileModel> createEditProfileDialog() {
        Dialog<ClientProfileModel> dialog = new Dialog<>();
        dialog.setTitle("Modifier le profil");
        dialog.setHeaderText("Modifier vos informations personnelles");

        ButtonType saveButton = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes()
                .addAll(saveButton, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(20));

        TextField txtNom = new TextField();
        TextField txtPrenom = new TextField();
        TextField txtTelephone = new TextField();
        TextField txtAdresse = new TextField();

        if (currentProfile != null) {
            txtNom.setText(currentProfile.getNom());
            txtPrenom.setText(currentProfile.getPrenom());
            txtTelephone.setText(currentProfile.getTelephone());
            txtAdresse.setText(currentProfile.getAdresse());
        }

        grid.add(new Label("Nom:"), 0, 0);
        grid.add(txtNom, 1, 0);
        grid.add(new Label("Prénom:"), 0, 1);
        grid.add(txtPrenom, 1, 1);
        grid.add(new Label("Téléphone:"), 0, 2);
        grid.add(txtTelephone, 1, 2);
        grid.add(new Label("Adresse:"), 0, 3);
        grid.add(txtAdresse, 1, 3);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(btn -> {
            if (btn == saveButton) {

                if (!validateProfileFields(txtNom, txtPrenom, txtTelephone)) {
                    return null;
                }

                // ✅ On modifie l'objet EXISTANT
                currentProfile.setNom(txtNom.getText().trim());
                currentProfile.setPrenom(txtPrenom.getText().trim());
                currentProfile.setTelephone(txtTelephone.getText().trim());
                currentProfile.setAdresse(txtAdresse.getText().trim());

                return currentProfile;
            }
            return null;
        });

        return dialog;
    }

    // ================= CHANGE PASSWORD =================

    @FXML
    private void handleChangePassword() {
        Dialog<String[]> dialog = createChangePasswordDialog();
        Optional<String[]> result = dialog.showAndWait();

        result.ifPresent(passwords -> {
            try {
                clientProfileService.changePassword(
                        passwords[0], passwords[1]);
                showAlert(Alert.AlertType.INFORMATION,
                        "Succès", "Mot de passe changé avec succès");
            } catch (Exception ex) {
                LOGGER.log(Level.SEVERE, "Erreur changement mot de passe client", ex);
                showAlert(Alert.AlertType.ERROR,
                        "Erreur", ex.getMessage());
            }
        });
    }

    private Dialog<String[]> createChangePasswordDialog() {
        Dialog<String[]> dialog = new Dialog<>();
        dialog.setTitle("Changer le mot de passe");

        ButtonType saveBtn = new ButtonType("Changer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes()
                .addAll(saveBtn, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(20));

        PasswordField oldPwd = new PasswordField();
        PasswordField newPwd = new PasswordField();
        PasswordField confirmPwd = new PasswordField();

        grid.add(new Label("Ancien mot de passe:"), 0, 0);
        grid.add(oldPwd, 1, 0);
        grid.add(new Label("Nouveau:"), 0, 1);
        grid.add(newPwd, 1, 1);
        grid.add(new Label("Confirmer:"), 0, 2);
        grid.add(confirmPwd, 1, 2);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(btn -> {
            if (btn == saveBtn) {
                if (oldPwd.getText().isEmpty()
                        || newPwd.getText().length() < 8
                        || !newPwd.getText().equals(confirmPwd.getText())) {
                    showAlert(Alert.AlertType.WARNING,
                            "Attention", "Mot de passe invalide");
                    return null;
                }
                return new String[] { oldPwd.getText(), newPwd.getText() };
            }
            return null;
        });

        return dialog;
    }

    // ================= VALIDATION =================

    private boolean validateProfileFields(
            TextField nom, TextField prenom, TextField tel) {

        if (nom.getText().trim().isEmpty()
                || prenom.getText().trim().isEmpty()
                || tel.getText().trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING,
                    "Attention", "Tous les champs sont obligatoires");
            return false;
        }

        if (!tel.getText().matches("^[0-9+\\-\\s()]{10,20}$")) {
            showAlert(Alert.AlertType.WARNING,
                    "Attention", "Téléphone invalide");
            return false;
        }
        return true;
    }

    // ================= ALERT =================

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML
    private void handleBack() {
        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource("/fxml/client_dashboard.fxml"));
            Scene scene = btnBack.getScene();
            scene.setRoot(root);
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR,
                    "Erreur", "Impossible de retourner au catalogue");
        }
    }

}
