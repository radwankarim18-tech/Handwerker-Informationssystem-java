package de.oop3.dlg.scene;

import java.net.URL;
import java.util.ResourceBundle;

import de.oop3.application.Hauptmenue;
import de.oop3.awk.model.Ressource;
import de.oop3.dlg.ControlledScreen;
import de.oop3.dlg.ScreensController;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class RessourceAnlegenController implements Initializable, ControlledScreen{

    @FXML Button bt_speichern;
    @FXML Button bt_backToHauptmenue;
    @FXML Button bt_ressourcenListeAnzeigen;
    @FXML TextField tf_name;
    @FXML TextField tf_art;
    @FXML TextField tf_kostensatz;
    @FXML Label l_ergebnis;

    ScreensController controller;

    @Override
    public void setScreenParent(ScreensController screenPage) {
        controller = screenPage;
    }

    @FXML
    public void backToHauptMenue(){
        controller.setScreen(Hauptmenue.MAIN_SCREEN);
    }

    @FXML
    public void speichern(){
        String message = "";
        double kostensatzDouble = 0.0;

        if (tf_name.getText().isBlank()) {
            message += "\nFehler bei Name!";
        }

        if (tf_art.getText().isBlank()) {
            message +="\nFehler bei Art!";
        }

        try {
            kostensatzDouble = Double.parseDouble(tf_kostensatz.getText());
            if (tf_kostensatz.getText().isBlank()) {
                message += "\nFehler bei Kostensatz!";
            }
        } catch (NumberFormatException e) {
            message += "\nZahl eingeben und keine Buchstaben!";
            e.getMessage();
        }

        if (message.equals("")) {
            Ressource ressource = new Ressource(tf_name.getText(), tf_art.getText(), kostensatzDouble);
            controller.getRessourcenManager().ressourceSpeichern(ressource);
            message += "Ressource erfolgreich gespeichert";
            l_ergebnis.setText(message);
        } else {
            l_ergebnis.setText(message);
        }
    }

    @FXML
    public void listeAnzeigen(){
        controller.setScreen(Hauptmenue.RESSOURCENLISTE_SCREEN);
    }

    @Override
    public void initData() {

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }


}