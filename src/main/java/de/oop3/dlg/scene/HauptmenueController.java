package de.oop3.dlg.scene;

import java.net.URL;
import java.util.ResourceBundle;

import de.oop3.application.Hauptmenue;
import de.oop3.dlg.ControlledScreen;
import de.oop3.dlg.ScreensController;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

public class HauptmenueController implements Initializable, ControlledScreen{
    
    @FXML Button bt_alleAuftraegeAnzeigen;
    @FXML Button bt_alleKundenAnzeigen;
    @FXML Button bt_auftragAnlegen;
    @FXML Button bt_kundeAnlegen;
    @FXML Button bt_ressourceAnlegen;
    @FXML Button bt_ressourcenListe;
    @FXML Button bt_selectAuftragFuerRechnung;

    private ScreensController controller;

    @FXML 
    public void bt_alleKundenAnzeigen(){
        controller.setScreen(Hauptmenue.KUNDENLISTE_SCREEN);
    }

    @FXML 
    public void bt_alleAuftraegeAnzeigen(){
        controller.setScreen(Hauptmenue.AUFTRAGLISTE_SCREEN);
    }

    @FXML 
    public void bt_auftragAnlegen(){
        controller.setScreen(Hauptmenue.AUFTRAG_ANLEGEN_SCREEN);
    }

    @FXML 
    public void bt_kundeAnlegen(){
        controller.setScreen(Hauptmenue.KUNDE_ANLEGEN_SCREEN);
    }

    @FXML 
    public void bt_ressourceAnlegen(){
        controller.setScreen(Hauptmenue.RESSOURCE_ANLEGEN_SCREEN);
    }

    @FXML
    public void bt_ressourcenListe(){
        controller.setScreen(Hauptmenue.RESSOURCENLISTE_SCREEN);
    }

    @FXML
    public void selectAuftragFuerRechnung(){
        controller.setScreen(Hauptmenue.SELECTAUFTRAGFUERRECHNUNG_SCREEN);
    }
    
    public ScreensController getController() {
        return controller;
    }
    public void setController(ScreensController controller) {
        this.controller = controller;
    }

    @Override
    public void initData() {

    }

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {

    }

    @Override
    public void setScreenParent(ScreensController screenPage) {
        this.controller = screenPage;
    }
}
