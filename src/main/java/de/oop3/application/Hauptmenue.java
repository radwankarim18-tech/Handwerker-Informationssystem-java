package de.oop3.application;

import java.util.Optional;

import de.oop3.awk.usecase.IAuftragverwalter;
import de.oop3.awk.usecase.IKundenverwalter;
import de.oop3.awk.usecase.IRessourcenVerwalter;
import de.oop3.awk.usecase.impl.Auftragverwalter;
import de.oop3.awk.usecase.impl.EinsatzVerwalter;
import de.oop3.awk.usecase.impl.IEinsatzVerwalter;
import de.oop3.awk.usecase.impl.Kundenverwalter;
import de.oop3.awk.usecase.impl.RessourcenVerwalter;
import de.oop3.dlg.ScreensController;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

public class Hauptmenue extends Application{

    private Stage mainStage;
	private IKundenverwalter kundenManager;
	private IAuftragverwalter auftragManager;
    private IRessourcenVerwalter ressourcenManager;
	private IEinsatzVerwalter einsatzVerwalter;
	
	public static final String MAIN_SCREEN = "main";
	public static final String MAIN_SCREEN_FXML = "dlg/scene/Hauptmenue.fxml";
	public static final String KUNDENLISTE_SCREEN = "scene1";
	public static final String KUNDENLISTE_SCREEN_FXML = "dlg/scene/Kundenliste.fxml";
	public static final String AUFTRAG_ANLEGEN_SCREEN = "scene2";
	public static final String AUFTRAG_ANLEGEN_SCREEN_FXML = "dlg/scene/AuftragAnlegen.fxml";
	public static final String KUNDE_ANLEGEN_SCREEN = "scene3";
	public static final String KUNDE_ANLEGEN_SCREEN_FXML = "dlg/scene/KundenAnlegen.fxml";
	public static final String RESSOURCE_ANLEGEN_SCREEN = "scene4";
	public static final String RESSOURCE_ANLEGEN_SCREEN_FXML = "dlg/scene/RessourceAnlegen.fxml";
	public static final String RESSOURCENLISTE_SCREEN = "scene7";
	public static final String RESSOURCENLISTE_SCREEN_FXML = "dlg/scene/RessourcenListe.fxml";
	//public static final String AUFTRAG_NACH_KUNDE_SUCHEN = "scene5";
	//public static final String AUFTRAG_NACH_KUNDE_SUCHEN_FXML = "dlg/scene/AuftragKunde.fxml";
	public static final String AUFTRAGLISTE_SCREEN = "scene6";
	public static final String AUFTRAGLISTE_SCREEN_FXML = "dlg/scene/Auftragliste.fxml";
	public static final String STUNDENEINGEBEN_SCREEN = "scene8";
	public static final String STUNDENEINGEBEN_SCREEN_FXML = "dlg/scene/StundenEingeben.fxml";
	public static final String SELECTAUFTRAGFUERRECHNUNG_SCREEN = "scene9";
	public static final String SELECTAUFTRAGFUERRECHNUNG_SCREEN_FXML = "dlg/scene/SelectAuftragFuerRechnung.fxml";
	public static final String ERSTELLERECHNUNG_SCREEN = "scene10";
	public static final String ERSTELLERECHNUNG_SCREEN_FXML = "dlg/scene/Rechnung.fxml";

	@Override
	public void start(Stage primaryStage) {
		
		this.mainStage = primaryStage;
		
		ScreensController mainContainer = new ScreensController();
		
		this.kundenManager = new Kundenverwalter();
		this.auftragManager = new Auftragverwalter();
		this.ressourcenManager = new RessourcenVerwalter();
		this.einsatzVerwalter = new EinsatzVerwalter();

		mainContainer.setKundenManager(this.kundenManager);
		mainContainer.setAuftragManager(this.auftragManager);
		mainContainer.setRessourcenManager(ressourcenManager);
		mainContainer.setEinsatzVerwalter(einsatzVerwalter);
		
		mainContainer.loadScreen(Hauptmenue.MAIN_SCREEN, Hauptmenue.MAIN_SCREEN_FXML);
		mainContainer.loadScreen(Hauptmenue.KUNDENLISTE_SCREEN, Hauptmenue.KUNDENLISTE_SCREEN_FXML);
		mainContainer.loadScreen(Hauptmenue.AUFTRAG_ANLEGEN_SCREEN, Hauptmenue.AUFTRAG_ANLEGEN_SCREEN_FXML);
		mainContainer.loadScreen(Hauptmenue.KUNDE_ANLEGEN_SCREEN, Hauptmenue.KUNDE_ANLEGEN_SCREEN_FXML);
		mainContainer.loadScreen(Hauptmenue.RESSOURCE_ANLEGEN_SCREEN,  Hauptmenue.RESSOURCE_ANLEGEN_SCREEN_FXML);
		//mainContainer.loadScreen(Hauptmenue.AUFTRAG_NACH_KUNDE_SUCHEN, Hauptmenue.AUFTRAG_NACH_KUNDE_SUCHEN_FXML);
		mainContainer.loadScreen(Hauptmenue.AUFTRAGLISTE_SCREEN, Hauptmenue.AUFTRAGLISTE_SCREEN_FXML);
		mainContainer.loadScreen(Hauptmenue.RESSOURCENLISTE_SCREEN, Hauptmenue.RESSOURCENLISTE_SCREEN_FXML);
		mainContainer.loadScreen(Hauptmenue.STUNDENEINGEBEN_SCREEN, Hauptmenue.STUNDENEINGEBEN_SCREEN_FXML);
		mainContainer.loadScreen(Hauptmenue.SELECTAUFTRAGFUERRECHNUNG_SCREEN, Hauptmenue.SELECTAUFTRAGFUERRECHNUNG_SCREEN_FXML);
		mainContainer.loadScreen(Hauptmenue.ERSTELLERECHNUNG_SCREEN, Hauptmenue.ERSTELLERECHNUNG_SCREEN_FXML);
		
		mainContainer.setScreen(Hauptmenue.MAIN_SCREEN);
		
		
		try {
			Group root = new Group();
			root.getChildren().addAll(mainContainer);
			Scene scene = new Scene(root);
			//scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.setOnCloseRequest(confirmCloseEventHandler);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	private EventHandler<WindowEvent> confirmCloseEventHandler = event -> {
    	//Quelle: http://stackoverflow.com/questions/29710492/javafx-internal-close-request
        Alert closeConfirmation = new Alert(
                Alert.AlertType.CONFIRMATION,
                "Are you sure you want to exit?"
        );
        Button exitButton = (Button) closeConfirmation.getDialogPane().lookupButton(
                ButtonType.OK
        );
        exitButton.setText("Exit");
        closeConfirmation.setHeaderText("Confirm Exit");
        closeConfirmation.initModality(Modality.APPLICATION_MODAL);
        closeConfirmation.initOwner(mainStage);

        // normally, you would just use the default alert positioning,
        // but for this simple sample the main stage is small,
        // so explicitly position the alert so that the main window can still be seen.
        closeConfirmation.setX(mainStage.getX() + 150);
        closeConfirmation.setY(mainStage.getY() - 300 + mainStage.getHeight());

        Optional<ButtonType> closeResponse = closeConfirmation.showAndWait();
        if (!ButtonType.OK.equals(closeResponse.get())) {
            event.consume();
        }
    };
	
	public static void main(String[] args) {
		launch(args);
	}
}