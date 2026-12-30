package de.oop3.dlg.scene;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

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

public class SelectAuftragRechnungController implements Initializable, ControlledScreen{

    @FXML TableView<Auftrag> tv_auftraege;
    @FXML TableColumn<Auftrag, Integer> tc_auftragId;
    @FXML TableColumn<Auftrag, LocalDate> tc_datum;
    @FXML TableColumn<Auftrag, Boolean> tc_status;
    @FXML TableColumn<Auftrag, Boolean> tc_bezahlt;
    @FXML Button bt_erstelleRechnung;
    @FXML Button bt_aktualisieren;
    @FXML Button bt_backToHauptmenue;
    @FXML Label l_ergebnis;

    ScreensController controller;

    ObservableList<Auftrag> auftraege = FXCollections.observableArrayList();

    @FXML
    public void SelectAuftrag(){
        Auftrag selectedAuftrag = tv_auftraege.getSelectionModel().getSelectedItem();
        if (selectedAuftrag != null) {
            controller.setAktuellerAuftrag(selectedAuftrag);
            l_ergebnis.setText("Auftrag " + selectedAuftrag.getAuftrag_nr() + " ausgewählt");
            controller.setScreen(Hauptmenue.ERSTELLERECHNUNG_SCREEN);
        }
    }

    @FXML
    public void aktualisieren(){
        auftraege.clear();

        List<Auftrag> gefilterteAuftraege = controller.getAuftragManager().findeAlleAuftraege()
            .stream()
            .filter(a -> a.getStatus() == true && a.getAbgerechnet() == false)
            .collect(Collectors.toList());

        auftraege.addAll(gefilterteAuftraege);
        
        tv_auftraege.setItems(auftraege);
    }

    @FXML
    public void backToHauptMenue(){
        controller.setScreen(Hauptmenue.MAIN_SCREEN);
    }

    @Override
    public void setScreenParent(ScreensController screenPage) {
        controller = screenPage;
    }

    @Override
    public void initData() {
        aktualisieren();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tc_auftragId.setCellValueFactory(new PropertyValueFactory<Auftrag, Integer>("auftrag_nr"));
        tc_datum.setCellValueFactory(new PropertyValueFactory<Auftrag, LocalDate>("datum"));
        tc_status.setCellValueFactory(new PropertyValueFactory<Auftrag, Boolean>("status"));
        tc_bezahlt.setCellValueFactory(new PropertyValueFactory<Auftrag, Boolean>("abgerechnet"));
    }
    
}
