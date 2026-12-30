package de.oop3.dlg;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import de.oop3.awk.model.Auftrag;
import de.oop3.awk.model.Ressource;
import de.oop3.awk.usecase.IAuftragverwalter;
import de.oop3.awk.usecase.IKundenverwalter;
import de.oop3.awk.usecase.IRessourcenVerwalter;
import de.oop3.awk.usecase.impl.IEinsatzVerwalter;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

public class ScreensController extends StackPane{

    private HashMap<String, Node> screens = new HashMap<>();
	private HashMap<String, ControlledScreen> controllers = new HashMap<>();  
	public static String sourcePath = "";
	private IKundenverwalter kundenManager;
	private IAuftragverwalter auftragManager;
	private IRessourcenVerwalter ressourcenManager;
	private IEinsatzVerwalter einsatzVerwalter;
	private Auftrag aktuellerAuftrag;
	private List<Ressource> gewaehlteRessource = new ArrayList<Ressource>();
	
	public IEinsatzVerwalter getEinsatzVerwalter() {
		return einsatzVerwalter;
	}

	public void setEinsatzVerwalter(IEinsatzVerwalter einsatzVerwalter) {
		this.einsatzVerwalter = einsatzVerwalter;
	}

	public Auftrag getAktuellerAuftrag() {
		return aktuellerAuftrag;
	}

	public void setAktuellerAuftrag(Auftrag aktuellerAuftrag) {
		this.aktuellerAuftrag = aktuellerAuftrag;
	}

	public List<Ressource> getGewaehlteRessource() {
		return gewaehlteRessource;
	}

	public void setGewaehlteRessource(List<Ressource> gewaehlteRessource) {
		this.gewaehlteRessource = gewaehlteRessource;
	}

	public IRessourcenVerwalter getRessourcenManager() {
		return ressourcenManager;
	}

	public void setRessourcenManager(IRessourcenVerwalter ressourcenManager) {
		this.ressourcenManager = ressourcenManager;
	}


	public ScreensController(){
		super();
	}
	
	
	public void addScreen(String name, Node screen) { 
	       screens.put(name, screen); 
	   } 
	
	public boolean loadScreen(String name, String resource) { 
		System.out.println("Name: "+name);
		System.out.println("Resource: "+resource);

		String file = System.getProperty("user.dir")+"/target/classes/"+resource;
		System.out.println(file);
		
	    try { 

	       FXMLLoader myLoader = new FXMLLoader();
	       File f = new File(file);
	       URL url = f.toURI().toURL();
	       myLoader.setLocation(url);
//	       System.out.println("Location: "+myLoader.getLocation());
	       
	       Parent loadScreen = (Parent) myLoader.load(); 
	       ControlledScreen myScreenControler = 
	              ((ControlledScreen) myLoader.getController());
	       this.controllers.put(name, myScreenControler);
	       myScreenControler.setScreenParent(this); 
	       addScreen(name, loadScreen); 
	       System.out.println("Anzahl Screens: "+screens.size());
	       return true; 
	     }catch(Exception e) { 
	    	 System.out.println("Fehler beim laden von "+file);
	    	 e.printStackTrace();
	    	 return false; 
	     }
	     
	} 

	
	public boolean setScreen(final String name) { 
	     
		Node screenToRemove;
        if(screens.get(name) != null){   //screen loaded
        	 if(!getChildren().isEmpty()){    //if there is more than one screen
        		 	getChildren().add(0, screens.get(name));     //add the screen
        		 	screenToRemove = getChildren().get(1);
        		 	getChildren().remove(1);                    //remove the displayed screen
        	 }else{
        		 getChildren().add(screens.get(name));       //no one else been displayed, then just show
        	}
        	this.controllers.get(name).initData();  // Aufruf der InitData in jedem Controller beim Szenewechsel (z.B. zum Aktualisieren der TableView)
        	return true;
         }else {
        	 System.out.println("screen hasn't been loaded!!! \n");
        	 return false;
         }     
	}
	
	public boolean unloadScreen(String name) { 
	
		if(screens.remove(name) == null) { 
			System.out.println("Screen didn't exist"); 
	        return false; 
	      } else { 
	           return true; 
	     } 
	}

	public void print() {
		Set<String> keys = screens.keySet();
		Iterator<String> it = keys.iterator();
		while (it.hasNext()){
			System.out.println("key: "+it.next());
		} 
		
	}

	public void setKundenManager(IKundenverwalter kundenManager) {
		this.kundenManager = kundenManager;
	}
	
	public IKundenverwalter getKundenManager(){
		return this.kundenManager;
	}
		
	public void setAuftragManager(IAuftragverwalter auftragManager){
		this.auftragManager = auftragManager;
	}
	public IAuftragverwalter getAuftragManager(){
		return this.auftragManager;
	}
	
	public ControlledScreen getController(String name){
		return this.controllers.get(name);
	}
}
