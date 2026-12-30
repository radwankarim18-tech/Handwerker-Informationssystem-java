import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import de.oop3.awk.model.Adresse;
import de.oop3.awk.model.Auftrag;
import de.oop3.awk.model.Kunde;
import de.oop3.awk.model.Ressource;
import de.oop3.awk.usecase.IAuftragverwalter;
import de.oop3.awk.usecase.IKundenverwalter;
import de.oop3.awk.usecase.IRessourcenVerwalter;
import de.oop3.awk.usecase.impl.Auftragverwalter;
import de.oop3.awk.usecase.impl.Kundenverwalter;
import de.oop3.awk.usecase.impl.RessourcenVerwalter;

public class TestAWF1und2 {

    // Objekte immer vor Methode initialisieren, damit man die in Methode löschen wieder nutzen kann
    IKundenverwalter kundenverwalter = new Kundenverwalter();
    Kunde k1;

    @Test // AWF 1
    public void createKunde() {

        {
            Adresse ad1 = new Adresse("Caprivistrasse", 1, 49393, "Osnabrück");
            k1 = new Kunde("Max", "Mustermann", ad1);

            kundenverwalter.kundeSpeichern(k1);

            // Use Case "Kunde suchen (laden)" erfüllt
            // --> Wichtig in Klausur, nicht nur speichern und mit sysout
            // anzeigen, sondern auch einzelne Methoden wie
            // laden testen!
            Kunde gesuchterKunde = kundenverwalter.ladeKunde(k1.getKunde_nr());

            System.out.println("Gesuchter Kunde: " +
                    gesuchterKunde.getVorname() + " " +
                    gesuchterKunde.getNachname() + " " + gesuchterKunde.getAdresse());

            k1.setVorname("Hans");
            k1.setNachname("Müller");
            System.out.println(
                    kundenverwalter.updateKunde(k1).getVorname() + " " + kundenverwalter.updateKunde(k1).getNachname());

        }
    }

    IRessourcenVerwalter rvw = new RessourcenVerwalter();
    IAuftragverwalter avw = new Auftragverwalter();

    Adresse ad2;
    Kunde k2;
    Ressource r1;
    Auftrag af1;

    @Test // AWF 2 und 3
    public void createAuftragAndRessource() {

        {
            ad2 = new Adresse("Bauerstrasse", 5, 40872, "Beispielstadt");
            k2 = new Kunde("Anna", "Musterfrau", ad2);
            r1 = new Ressource("Eisen", "Maschine", 40.50);

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
            LocalDate datum1 = LocalDate.parse("16.11.2026", formatter);
            af1 = new Auftrag(k2, datum1, "Auftrag spätestens nach 2 Wochen erledigen");

            System.out.println("Kunde speichern: " + kundenverwalter.kundeSpeichern(k2));
            System.out.println("Ressource speichern: " + rvw.ressourceSpeichern(r1));
            System.out.println("Auftrag speichern: " + avw.auftragSpeichern(af1));

            // Add und danach Remove sehr wichtig, sonst Fehler bei Beziehung zwischen Kunde
            // und Auftrag
            assertTrue(k2.addAuftrag(af1));
            assertTrue(k2.removeAuftrag(af1));

            System.out.println();

            af1.setBeschreibung("Bis 16 Uhr beenden");
            System.out.println(avw.updateAuftrag(af1).getBeschreibung());

            // Nicht so sinnvoll, oben mit ladeKunde in Test1 deutlich besser
            // da man so einen konkreten Use Case testet
            // das reicht in Klausur nicht aus!
            /*
             * System.out.println();
             * System.out.println(r1);
             * System.out.println();
             * System.out.println(af1);
             */

            // Besser:
            Kunde gesuchterKunde = kundenverwalter.ladeKunde(k2.getKunde_nr());
            System.out.println(gesuchterKunde.getVorname() + " " + gesuchterKunde.getNachname());
            Ressource gesuchteRessource = rvw.ladeRessource(r1.getRessource_nr());
            System.out.println(gesuchteRessource.getRessource_name() + " " + gesuchteRessource.getKostensatz());
            Auftrag gesuchteAuftrag = avw.ladeAuftrag(af1.getAuftrag_nr());
            System.out.println(gesuchteAuftrag.getAuftrag_nr() + " " + gesuchteAuftrag.getBeschreibung());

        }
    }

    // Testet Use-Case Löschen UND löscht diese aus der DB
    // Wird nach jedem Test durchgeführts
    @AfterEach
    public void allesWiederLoeschen() {

        // WICHTIG: erst Auftrag löschen, dann Kunde. Umgekehrt würde einen Fehler
        // auslösen,
        // da Auftrag af1 auf Kunde k2 verweist.
        if (af1 != null) {
            avw.deleteAuftrag(af1.getAuftrag_nr());
        }
        if (k1 != null) {
            kundenverwalter.deleteKunde(k1);
        }

        if (k2 != null) {
            kundenverwalter.deleteKunde(k2);
        }

        if (r1 != null) {
            rvw.deleteRessource(r1);
        }
    }

}
