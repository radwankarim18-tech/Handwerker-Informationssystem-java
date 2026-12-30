package de.oop3.dlg.scene;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import de.oop3.application.Hauptmenue;
import de.oop3.awk.model.Auftrag;
import de.oop3.awk.model.Einsatz;
import de.oop3.awk.model.Ressource;
import de.oop3.dlg.ControlledScreen;
import de.oop3.dlg.ScreensController;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ErstelleRechnungController implements Initializable, ControlledScreen{

    @FXML Label l_ergebnis;
    @FXML Label l_endErgebnis;
    @FXML Label l_bestaetigung;
    @FXML Button bt_backToHauptmenue;
    @FXML Button bt_abgerechnet;

    ScreensController controller;

    @Override
    public void setScreenParent(ScreensController screenPage) {
        controller = screenPage;
    }

    @FXML
    public void abgerechnet(){
        controller.getAuftragManager().setAbgerechnetVonAuftrag(controller.getAktuellerAuftrag());
        l_bestaetigung.setText("Auftrag wurde erfolgreich abgerechnet");
    }

    @FXML
    public void backToHauptMenue(){
        controller.setScreen(Hauptmenue.MAIN_SCREEN);
    }

    @Override
    public void initData() {
        Auftrag auftrag = controller.getAktuellerAuftrag();
        List<Einsatz> alleEinsaetze = controller.getEinsatzVerwalter().ladeAlleEinsaetzeVonAuftrag(auftrag.getAuftrag_nr());

        String message = "";

        for (Einsatz einsatz : alleEinsaetze) {
            Ressource ressource = einsatz.getRessource();
            
            message += "\nGenutzte Ressource: " + ressource.getRessource_name() + 
                "\nEingesetzte Stunden: " + einsatz.getStunden() + 
                "\nGesamtkosten der Ressource: " + (einsatz.getStunden() * einsatz.getStundenSatz()) + "\n";

        }

        l_ergebnis.setText(message);

        //double gesamtKosten = controller.getAuftragManager().berechneKosten(gesamterAuftrag);

        double gesamtKosten = auftrag.getAlleEinsaetze()
            .stream()
            .mapToDouble(a -> a.getStunden() * a.getStundenSatz())
            .sum();

        l_endErgebnis.setText("Gesamtkosten: " + gesamtKosten + "EUR");

    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
    
}
