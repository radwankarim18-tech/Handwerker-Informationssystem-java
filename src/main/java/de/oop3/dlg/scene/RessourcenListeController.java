package de.oop3.dlg.scene;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import de.oop3.application.Hauptmenue;
import de.oop3.awk.model.Ressource;
import de.oop3.dlg.ControlledScreen;
import de.oop3.dlg.ScreensController;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class RessourcenListeController implements Initializable, ControlledScreen {
    @FXML
    TableView<Ressource> tv_ressourcen;
    @FXML
    TableColumn<Ressource, Integer> tc_ressourcenNr;
    @FXML
    TableColumn<Ressource, String> tc_ressourcenName;
    @FXML
    TableColumn<Ressource, String> tc_art;
    @FXML
    TableColumn<Ressource, Double> tc_kostensatz;
    @FXML
    Button bt_aktualisieren;
    @FXML
    Button bt_backToHauptMenue;
    @FXML
    Button bt_selectRessource;
    @FXML
    Button bt_stundenEintragen;
    @FXML
    Label l_selectedRessource;
    @FXML
    Button bt_remove;

    private ScreensController controller;

    List<Ressource> alleRessourcen = new ArrayList<Ressource>();

    ObservableList<Ressource> ressourcen = FXCollections.observableArrayList();

    @FXML
    public void removeRessource() {
        List<Ressource> selectedRessourcen = tv_ressourcen.getSelectionModel().getSelectedItems();

        // alleRessourcen.stream().filter(r ->
        // !selectedRessourcen.contains(r)).toList();

        selectedRessourcen.forEach(r -> controller.getRessourcenManager().deleteRessource(r));

        alleRessourcen.removeAll(selectedRessourcen);

        bt_aktualisieren();
    }

    @FXML
    public void bt_aktualisieren() {
        List<Ressource> data = controller.getRessourcenManager().findeAlleRessourcen();

        ressourcen.clear();

        // Über data iterieren und alles in ressourcen speichern
        // Alternativ: ressourcen.addAll(data);
        data.forEach(d -> ressourcen.add(d));

        tv_ressourcen.setItems(ressourcen);

    }

    @FXML
    public void selectRessource() {
        // Liste leeren, sonst bleiben die alten Inhalte
        alleRessourcen.clear();

        /*
         * Ressource r = tv_ressourcen.getSelectionModel().getSelectedItem();
         * 
         * // Prüfen ob gewählte Ressource nicht null und auch nicht bereits
         * // gewählt wurde
         * if (r != null && !alleRessourcen.contains(r)) {
         * alleRessourcen.add(r);
         * l_selectedRessource.setText(r.getRessource_name() + " gewählt");
         * } else {
         * l_selectedRessource.
         * setText("Ressource nicht vorhanden, oder bereits ausgewählt");
         * }
         */

        for (Ressource r : tv_ressourcen.getSelectionModel().getSelectedItems()) {
            if (!alleRessourcen.contains(r)) {
                alleRessourcen.add(r);
            }
        }
        l_selectedRessource.setText(alleRessourcen.size() + " Ressource(n) gewählt");
    }

    @FXML
    public void stundenEintragen() {

        // StundenEingebenController con = new StundenEingebenController();
        // con.setRessourcen(alleRessourcen);
        // con.setAuftrag(auftrag);
        controller.setGewaehlteRessource(new ArrayList<>(alleRessourcen));
        controller.setScreen(Hauptmenue.STUNDENEINGEBEN_SCREEN);
    }

    @FXML
    public void bt_backToHauptMenue() {
        // Die Ressourcenliste erreichst man auch über das Hauptmenü, ohne einen Auftrag
        // zu wählen. Wenn man vorher in AWF 5 einen Auftrag für die Rechnung gewählt hat,
        // hängen die Stunden an diesem Auftrag, ganz ohne Fehlermeldung. Ist noch
        // keiner gewählt, gibt es einen NullPointerException.
        controller.setAktuellerAuftrag(null);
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
        tc_ressourcenNr.setCellValueFactory(new PropertyValueFactory<Ressource, Integer>("ressource_nr"));
        tc_ressourcenName.setCellValueFactory(new PropertyValueFactory<Ressource, String>("ressource_name"));
        tc_art.setCellValueFactory(new PropertyValueFactory<Ressource, String>("art"));
        tc_kostensatz.setCellValueFactory(new PropertyValueFactory<Ressource, Double>("kostensatz"));

        tv_ressourcen.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    }

}
