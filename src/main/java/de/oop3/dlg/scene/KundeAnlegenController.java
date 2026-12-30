package de.oop3.dlg.scene;

import java.net.URL;
import java.util.ResourceBundle;

import de.oop3.application.Hauptmenue;
import de.oop3.awk.model.Adresse;
import de.oop3.awk.model.Kunde;
import de.oop3.dlg.ControlledScreen;
import de.oop3.dlg.ScreensController;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class KundeAnlegenController implements Initializable, ControlledScreen{
    
    @FXML Button bt_backToHauptMenue;
    @FXML Button bt_speichern;
    @FXML Button bt_listeAnzeigen;
    @FXML Label l_ergebnis;
    @FXML TextField tf_vorname;
    @FXML TextField tf_nachname;
    @FXML TextField tf_strasse;
    @FXML TextField tf_plz;
    @FXML TextField tf_hausnummer;
    @FXML TextField tf_ort;

    private ScreensController controller;

    @FXML 
    public void speichern(){

        String message = "";
        int hausnummer = 0;
        int plz = 0;

        if (tf_vorname.getText().isBlank()) {
            message += "\n Fehler bei Vorname";
        }

        if (tf_nachname.getText().isBlank()) {
            message += "\n Fehler bei Nachname";
        }

        if (tf_strasse.getText().isBlank()) {
            message += "\n Fehler bei Strasse";
        }

        try {
            hausnummer = Integer.parseInt(tf_hausnummer.getText());
            if(tf_hausnummer.getText().isBlank()){
                message += "\n Fehler bei Hausnummer";
            }
        } catch (Exception e) {
            message += "\n Zahl bei Hausnummer eingeben!";
        }

        try {
            plz = Integer.parseInt(tf_plz.getText());
            if(tf_plz.getText().isBlank()){
                message += "\n Fehler bei PLZ";
            }
        } catch (Exception e) {
            message += "\n Zahl bei PLZ eingeben!";
        }

        if (tf_ort.getText().isBlank()) {
            message += "\n Fehler bei Ort";
        }

        if (message.equals("")) {
            // strasse, hausnummer, plz, ort
            Adresse adresse = new Adresse(tf_strasse.getText(), hausnummer, plz, tf_ort.getText());
            Kunde k = new Kunde(tf_vorname.getText(), tf_nachname.getText(), adresse);
            controller.getKundenManager().kundeSpeichern(k);
            message = "Kunde erfolgreich gespeichert";
            l_ergebnis.setText(message);

        } else {
            l_ergebnis.setText(message);
        }
    }

    @FXML 
    public void backToHauptMenue(){
        controller.setScreen(Hauptmenue.MAIN_SCREEN);
    }

    @FXML 
    public void listeAnzeigen(){
        controller.setScreen(Hauptmenue.KUNDENLISTE_SCREEN);
    }

    @Override
    public void setScreenParent(ScreensController screenPage) {
        controller = screenPage;
    }

    @Override
    public void initData() {

    }

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {

    }


}
