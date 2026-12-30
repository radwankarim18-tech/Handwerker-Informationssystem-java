package de.oop3.dlg.scene;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

import de.oop3.application.Hauptmenue;
import de.oop3.awk.model.Auftrag;
import de.oop3.dlg.ControlledScreen;
import de.oop3.dlg.ScreensController;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class AuftraglisteController implements Initializable, ControlledScreen {

    @FXML
    TableView<Auftrag> tv_auftrag;
    @FXML
    TableColumn<Auftrag, Integer> tc_AuftragNr;
    @FXML
    TableColumn<Auftrag, Integer> tc_KundenNr;
    @FXML
    TableColumn<Auftrag, LocalDate> tc_datum;
    @FXML
    TableColumn<Auftrag, String> tc_beschreibung;
    @FXML
    Button bt_aktualisieren;
    @FXML
    Button bt_backToHauptMenue;
    @FXML
    Button bt_selectAuftrag;
    @FXML
    Label l_selectedAuftrag;

    private ScreensController controller;

    ObservableList<Auftrag> auftraege = FXCollections.observableArrayList();

    @FXML
    public void bt_aktualisieren() {
        List<Auftrag> data = controller.getAuftragManager().findeAlleAuftraege();

        auftraege.clear();

        // Über data iterieren und alles in auftraege speichern
        // Alternativ: auftraege.addAll(data);
        data.forEach(d -> auftraege.add(d));

        tv_auftrag.setItems(auftraege);

    }

    @FXML
    public void selectAuftrag() {
        Auftrag auftrag = tv_auftrag.getSelectionModel().getSelectedItem();

        if (auftrag != null) {
            l_selectedAuftrag.setText(String.valueOf(auftrag.getAuftrag_nr()));

            // RessourcenListeController con = new RessourcenListeController();
            // con.setAuftrag(auftrag);

            // Statt Auftrag an neue Screen weiterzuleiten, erstellt man ein
            // Objekt Auftrag in ScreensController, worauf alle
            // Controller-Klassen zugriffen haben
            controller.setAktuellerAuftrag(auftrag);

            controller.setScreen(Hauptmenue.RESSOURCENLISTE_SCREEN);
        }
    }

    @FXML
    public void bt_backToHauptMenue() {
        controller.setScreen(Hauptmenue.MAIN_SCREEN);
    }

    @Override
    public void setScreenParent(ScreensController screenPage) {
        controller = screenPage;
    }

    @Override
    public void initData() {
        bt_aktualisieren();
    }

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        tc_AuftragNr.setCellValueFactory(new PropertyValueFactory<Auftrag, Integer>("auftrag_nr"));
        tc_KundenNr.setCellValueFactory(new PropertyValueFactory<Auftrag, Integer>("kunde_nr"));
        tc_datum.setCellValueFactory(new PropertyValueFactory<Auftrag, LocalDate>("datum"));
        tc_beschreibung.setCellValueFactory(new PropertyValueFactory<Auftrag, String>("beschreibung"));
    }

}
