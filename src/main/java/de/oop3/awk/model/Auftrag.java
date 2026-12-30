package de.oop3.awk.model;

import static jakarta.persistence.CascadeType.PERSIST;
import static jakarta.persistence.CascadeType.REFRESH;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;

@Entity 
@NamedQuery (name = "Auftrag.findeAuftraegeVonKundenNr", query = "Select a from Auftrag a where a.kunde.kunde_nr = :kdnr")
public class Auftrag implements Serializable{
    @Id 
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "AUFTRAGNUMMER")
    @SequenceGenerator (name = "AUFTRAGNUMMER", sequenceName = "AUFTRAGNR", allocationSize = 1)
    private int auftrag_nr;
    @ManyToOne (cascade = {PERSIST, REFRESH})
    private Kunde kunde;
    private LocalDate datum;
    @Column (length = 2000) // Begrenzt Zeichenlänge auf max.2000
    private String beschreibung;
    private boolean status; // True wenn beendet, false wenn noch bearbeitet
    private boolean abgerechnet; // True wenn bezahlt, false wenn noch nicht bezahlt (obwohl status == true). Für AWF 5
    @OneToMany (cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinTable (joinColumns = @JoinColumn (name = "Auftrag_auftragNr" , referencedColumnName = "auftrag_nr"))
    private List<Einsatz> alleEinsaetze; 
    //Auftrag → List<Einsatz> → jeder Einsatz → Ressource

    public static final String AUFTRAG_NAMED_QUERY = "Auftrag.findeAuftraegeVonKundenNr";
    
    public Auftrag(){}

    public Auftrag(Kunde kunde, LocalDate datum, String beschreibung) {
        this.kunde = kunde;
        this.datum = datum;
        this.beschreibung = beschreibung;
        this.status = false;
        this.abgerechnet = false;
        this.alleEinsaetze = new ArrayList<Einsatz>();
    }

    public int getAuftrag_nr() {
        return auftrag_nr;
    }

    public void setAuftrag_nr(int auftrag_nr) {
        this.auftrag_nr = auftrag_nr;
    }

    public Kunde getKunde() {
        return kunde;
    }

    public int getKunde_nr(){
        return kunde.getKunde_nr();
    }

    public void setKunde(Kunde kunde) {
        this.kunde = kunde;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public String getBeschreibung() {
        return beschreibung;
    }

    public void setBeschreibung(String beschreibung) {
        this.beschreibung = beschreibung;
    }

    public List<Einsatz> getAlleEinsaetze() {
        return alleEinsaetze;
    }

    public void setAlleEinsaetze(List<Einsatz> alleEinsaetze) {
        this.alleEinsaetze = alleEinsaetze;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public boolean getAbgerechnet() {
        return abgerechnet;
    }

    public void setAbgerechnet(boolean abgerechnet) {
        this.abgerechnet = abgerechnet;
    }

    @Override
    public String toString() {
        return "Auftrag [auftrag_nr=" + auftrag_nr + ", kunde=" + kunde.getKunde_nr() + ", datum=" + datum + ", beschreibung="
                + beschreibung + ", alleEinsaetze=" + alleEinsaetze + "]";
    }
}
