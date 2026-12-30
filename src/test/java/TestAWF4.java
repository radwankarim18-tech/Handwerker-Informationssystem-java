import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import de.oop3.awk.model.Adresse;
import de.oop3.awk.model.Auftrag;
import de.oop3.awk.model.Einsatz;
import de.oop3.awk.model.Kunde;
import de.oop3.awk.model.Ressource;
import de.oop3.awk.usecase.IAuftragverwalter;
import de.oop3.awk.usecase.IKundenverwalter;
import de.oop3.awk.usecase.IRessourcenVerwalter;
import de.oop3.awk.usecase.impl.Auftragverwalter;
import de.oop3.awk.usecase.impl.EinsatzVerwalter;
import de.oop3.awk.usecase.impl.IEinsatzVerwalter;
import de.oop3.awk.usecase.impl.Kundenverwalter;
import de.oop3.awk.usecase.impl.RessourcenVerwalter;

public class TestAWF4 {

    IAuftragverwalter avw = new Auftragverwalter();
    IRessourcenVerwalter rvw = new RessourcenVerwalter();
    IKundenverwalter kvw = new Kundenverwalter();
    IEinsatzVerwalter evw = new EinsatzVerwalter();

    Ressource r1;
    Ressource r2;
    Kunde k1;
    Auftrag af1;
    Einsatz e1;
    Einsatz e2;

    @Test
    public void testRessourcenAuftragZuordnen() {

        r1 = new Ressource("Eisen", "Rohstoff", 100.0);
        r2 = new Ressource("Motor", "Maschine", 50.0);
        k1 = new Kunde("Hans", "Müller", new Adresse("Strasse", 4, 40494, "Ort"));
        LocalDate date = LocalDate.of(2025, 04, 30);
        af1 = new Auftrag(k1, date, "Bis 16 Uhr");
        // Kostensatz von Ressource, damit der Stundensatz bei Einsatz und Ressource
        // gleich bleibt
        e1 = new Einsatz(r1, 50, r1.getKostensatz());
        e2 = new Einsatz(r2, 3, r2.getKostensatz());

        System.out.println("Kunde speichern: " + kvw.kundeSpeichern(k1));
        System.out.println("Auftrag speichern: " + avw.auftragSpeichern(af1));
        System.out.println("Ressource speichern: " + rvw.ressourceSpeichern(r1));
        System.out.println("Ressource speichern: " + rvw.ressourceSpeichern(r2));
        // Wichtig: auch die 2te Ressource speichern, sonst JPA Exception, da e2 auf
        // eine Ressource
        // verweist die nicht in DB gespeichert wurde
        System.out.println("Einsatz speichern: " + evw.einsatzSpeichern(e1));
        System.out.println("Einsatz speichern: " + evw.einsatzSpeichern(e2));

        //k1.addAuftrag(af1); braucht man nicht mehr da man mappedby = "kunde" hat
        // Wird in berechneKosten() erledigt
        // af1.getAlleEinsaetze().add(e1);

        if (af1.getAlleEinsaetze() == null) {
            System.out.println("Liste ist null");
        } else {
            System.out.println("Nicht null");
        }

        Map<Auftrag, List<Einsatz>> gesamterAuftrag = new HashMap<Auftrag, List<Einsatz>>();
        List<Einsatz> einsaetze = new ArrayList<>();
        einsaetze.add(e1);
        einsaetze.add(e2);

        gesamterAuftrag.put(af1, einsaetze);

        // Gesamtkosten: 5150.0 (50 * 100 + 3 * 50) --> richtig
        System.out.println("Gesamtkosten: " + avw.berechneKosten(gesamterAuftrag));
        // Status: true --> Auftrag erfolgreich beendet
        System.out.println("Status: " + af1.getStatus());

    }

    @AfterEach
    public void aufraeumen(){
        // Einsätze gehen von alleine weg, da man bei Auftrag cascade ALL hat
        if (af1 != null) {
            avw.deleteAuftrag(af1.getAuftrag_nr());
        }
        if (k1 != null) {
            kvw.deleteKunde(k1);
        }

        if (r2 != null) {
            rvw.deleteRessource(r2);
        }

        if (r1 != null) {
            rvw.deleteRessource(r1);
        }
    }
}
