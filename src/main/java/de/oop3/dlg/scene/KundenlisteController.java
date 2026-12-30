package de.oop3.dlg.scene;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import de.oop3.application.Hauptmenue;
import de.oop3.awk.model.Adresse;
import de.oop3.awk.model.Kunde;
import de.oop3.dlg.ControlledScreen;
import de.oop3.dlg.ScreensController;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class KundenlisteController implements Initializable, ControlledScreen{

    @FXML TableView<Kunde> tv_kunde;
    @FXML TableColumn<Kunde,Integer> tc_KundenNr;
    @FXML TableColumn<Kunde,String> tc_Vorname;
    @FXML TableColumn<Kunde,String> tc_Nachname;
    @FXML TableColumn<Kunde,Adresse> tc_Adresse;
    @FXML Button bt_aktualisieren;
    @FXML Button bt_backToHauptMenue;
    @FXML Button bt_remove;

    private ScreensController controller;

    ObservableList<Kunde> kundenListe = FXCollections.observableArrayList();

    @FXML 
    public void bt_aktualisieren(){
        List<Kunde> data = controller.getKundenManager().ladeAlleKunden();

        kundenListe.clear();

        data.forEach(k -> kundenListe.add(k));

        tv_kunde.setItems(kundenListe);

    }

    @FXML
    public void removeKunde(){
        Kunde selectedKunde = tv_kunde.getSelectionModel().getSelectedItem();
        controller.getKundenManager().deleteKunde(selectedKunde);
        
        bt_aktualisieren();
    }

    @FXML 
    public void bt_backToHauptMenue(){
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
		tc_KundenNr.setCellValueFactory(new PropertyValueFactory<Kunde, Integer>("kunde_nr"));
		tc_Vorname.setCellValueFactory(new PropertyValueFactory<Kunde, String>("vorname"));
        tc_Nachname.setCellValueFactory(new PropertyValueFactory<Kunde, String>("nachname"));
		tc_Adresse.setCellValueFactory(new PropertyValueFactory<Kunde, Adresse>("adresse"));
    }
    
}
