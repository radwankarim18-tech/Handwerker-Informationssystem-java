package de.oop3.dlg.scene;

import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class StundenEingebenController implements Initializable, ControlledScreen {

    ScreensController controller;

    List<Ressource> ressourcen = new ArrayList<Ressource>();
    Map<Auftrag, List<Einsatz>> gesamterAuftrag = new HashMap<Auftrag, List<Einsatz>>();
    List<Einsatz> einsaetze = new ArrayList<Einsatz>();
    Auftrag auftrag;

    @FXML
    Label l_ergebnis;
    @FXML
    Button bt_berechneKosten;
    @FXML
    Button bt_backToHauptmenue;
    @FXML
    CheckBox cb_beendet;

    @FXML
    private AnchorPane meinAnchorPane; // <-- Diese eine Verknüpfung brauchst man

    private List<TextField> generierteTextFields = new ArrayList<>();
    private List<Label> generierteLabels = new ArrayList<>();

    @FXML
    public void berechneKosten() {
        
        einsaetze.clear();
        gesamterAuftrag.clear();

        double stunden = 0.0;
        String message = "";
        double gesamtKosten = 0.0;

        for (int i = 0; i < generierteTextFields.size(); i++) {

            TextField textField = generierteTextFields.get(i);
            Ressource aktuelleRessource = ressourcen.get(i);

            if (textField.getText().isBlank()) {
                message += "\nTextfeld Stunden darf nicht leer sein!";
                continue;
            }

            try {
                stunden = Double.parseDouble(textField.getText());
                if (stunden == 0.0) {
                    message += "\nStunden = 0.0 ist unerlaubt!";
                }

                if (stunden < 0.0) {
                    message += "\nStunden < 0.0 ist unerlaubt!";
                }

            } catch (NumberFormatException e) {
                message += "\nGültige Zahl eingeben!";
            }

            if (message.equals("")) {
                // Objekt von Klasse Einsatz erstellen
                // Methode in AuftragManager aufrufen und Ergebnis hier einblenden
                // aktuelleRessource.getKostensatz() damit der Stundensatz identisch bleibt und
                // nicht verändert wird
                Einsatz einsatz = new Einsatz(aktuelleRessource, stunden, aktuelleRessource.getKostensatz());
                einsaetze.add(einsatz);
            }
        }

        if (message.isEmpty()) {
            gesamterAuftrag.put(auftrag, einsaetze);
            gesamtKosten = controller.getAuftragManager().berechneKosten(gesamterAuftrag);
            l_ergebnis.setText("Gesamtkosten von Auftrag " + auftrag.getAuftrag_nr() + ": " + gesamtKosten);
            bt_berechneKosten.setDisable(true); // Damit nicht 2mal gerechnet wird
        } else {
            l_ergebnis.setText(message);
        }

    }

    public List<Ressource> getRessourcen() {
        return ressourcen;
    }

    public void setRessourcen(List<Ressource> ressourcen) {
        this.ressourcen = ressourcen;
    }

    public void setAuftrag(Auftrag auftrag) {
        this.auftrag = auftrag;
    }

    @Override
    public void setScreenParent(ScreensController screenPage) {
        controller = screenPage;
    }

    // FÜR CHECKBOX
    @FXML
    public void beendetGesetzt() {
        if (cb_beendet.isSelected()) {
            controller.getAuftragManager().setStatusVonAuftrag(auftrag);
            l_ergebnis.setText("Auftrag " + auftrag.getAuftrag_nr() + " als beendet markiert");
        }
    }

    @FXML
    public void backToHauptmenue() {
        controller.setScreen(Hauptmenue.MAIN_SCREEN);
    }

    @Override
    public void initData() {
        auftrag = controller.getAktuellerAuftrag();
        ressourcen = controller.getGewaehlteRessource();

        bt_berechneKosten.setDisable(false);

        // Alte generierte Felder entfernen (anderen Elemente im AnchorPane
        // bleiben erhalten!)
        System.out.println("Anzahl Ressourcen: " + ressourcen.size()); // nur zum Testen

        meinAnchorPane.getChildren().removeAll(generierteTextFields);
        meinAnchorPane.getChildren().removeAll(generierteLabels);
        generierteTextFields.clear();
        generierteLabels.clear();

        double startX = 20.0;
        double startY = 80.0; // unter der Überschrift
        double abstandY = 35.0;
        double spaltenAbstand = 150.0;

        for (int i = 0; i < ressourcen.size(); i++) {
            double y = startY + i * abstandY; // wichtig: i * abstandY

            Label label = new Label(ressourcen.get(i).getRessource_name());
            label.setLayoutX(startX);
            label.setLayoutY(y + 4);

            TextField tf = new TextField();
            tf.setLayoutX(startX + spaltenAbstand);
            tf.setLayoutY(y);

            meinAnchorPane.getChildren().addAll(label, tf);
            generierteLabels.add(label);
            generierteTextFields.add(tf);
        }

        double ende = startY + ressourcen.size() * abstandY + 15;
        bt_berechneKosten.setLayoutY(ende);
        cb_beendet.setLayoutY(ende + 35);
        l_ergebnis.setLayoutY(ende + 70);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

}
