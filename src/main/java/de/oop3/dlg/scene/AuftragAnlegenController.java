package de.oop3.dlg.scene;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.ResourceBundle;

import de.oop3.application.Hauptmenue;
import de.oop3.awk.model.Auftrag;
import de.oop3.awk.model.Kunde;
import de.oop3.dlg.ControlledScreen;
import de.oop3.dlg.ScreensController;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class AuftragAnlegenController implements Initializable, ControlledScreen{

    @FXML TextField tf_beschreibung;
    @FXML TextField tf_datum;
    @FXML TextField tf_kundenId;
    @FXML Label l_ergebnis;
    @FXML Button bt_speichern;
    @FXML Button bt_alleAuftraegeAnzeigen;
    @FXML Button bt_alleKundenAnzeigen;
    @FXML Button bt_backToHauptMenue;

    ScreensController controller;
    DateTimeFormatter formatter = DateTimeFormatter
        .ofPattern("dd.MM.yyyy", Locale.GERMANY);

    @FXML 
    public void auftragSpeichern(){
        String message = "";
        LocalDate datum = null;
        int id = 0;

        try {
            id = Integer.parseInt(tf_kundenId.getText());
            if (tf_kundenId.getText().isBlank()) {
                message += "\nFehler bei Kunden-ID";
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
            message += "\nZahl eingeben!";
        }

        try {
            datum = LocalDate.parse(tf_datum.getText(), formatter);
            if (tf_datum.getText().isBlank()) {
                message += "\nDatum darf nicht leer!";
            }
        } catch (DateTimeParseException e) {
            e.printStackTrace();
            message += "\nFehler bei Datum. Richtiges Format beachten!";
        }

        if (tf_beschreibung.getText().isBlank()) {
            message += "\nggf. 'Nichts' schreiben";
        }

        if (message.equals("")) {
            Kunde gesuchterKunde = controller.getKundenManager().ladeKunde(id);
            Auftrag auftrag = new Auftrag(gesuchterKunde, datum, tf_beschreibung.getText());
            // Für Verknüpfungstabelle Kunde_Auftrag!
            gesuchterKunde.getKundenauftraege().add(auftrag);

            // Diese beiden Zeilen, damit in der Verknüpfungstabelle (KUNDE_AUFTRAG)
            // die Einträge gespeichert werden. Sonst ist diese Tabelle leer
            controller.getKundenManager().kundeSpeichern(gesuchterKunde);
            controller.getAuftragManager().auftragSpeichern(auftrag);
            
            message = "Auftrag erfolgreich gespeichert";
            l_ergebnis.setText(message);
        } else {
            l_ergebnis.setText(message);
        }
    }

    @FXML 
    public void alleAuftraegeAnzeigen(){
        controller.setScreen(Hauptmenue.AUFTRAGLISTE_SCREEN);
    }

    @Override
    public void setScreenParent(ScreensController screenPage) {
        controller = screenPage;
    }

    @FXML 
    public void backToHauptMenue(){
        controller.setScreen(Hauptmenue.MAIN_SCREEN);
    }

    @FXML 
    public void kundenlisteAnzeigen(){
        controller.setScreen(Hauptmenue.KUNDENLISTE_SCREEN);
    }

    @Override
    public void initData() {

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
    
}
