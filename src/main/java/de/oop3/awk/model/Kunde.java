package de.oop3.awk.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.CascadeType.PERSIST;
import static jakarta.persistence.CascadeType.REFRESH;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;

@Entity 
public class Kunde implements Serializable{
    @Id 
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "KUNDENNUMMER")
    @SequenceGenerator (name = "KUNDENNUMMER", sequenceName = "KUNDENNR", allocationSize = 1)
    private int kunde_nr;
    private String vorname;
    private String nachname;
    @OneToOne (cascade = {PERSIST, REFRESH})
    private Adresse adresse;
    @OneToMany (mappedBy = "kunde", cascade = {CascadeType.ALL})
    @JoinTable (joinColumns = @JoinColumn (name = "Kunde_kdnr", referencedColumnName = "kunde_nr"))
    private List<Auftrag> kundenauftraege;

    public Kunde(){
        this.adresse = new Adresse();
        this.kundenauftraege = new ArrayList<Auftrag>();
    }

    public Kunde(String vorname, String nachname, Adresse adresse) {
        this.vorname = vorname;
        this.nachname = nachname;
        this.adresse = adresse;
        this.kundenauftraege = new ArrayList<Auftrag>();
    }

    public int getKunde_nr() {
        return kunde_nr;
    }

    public void setKunde_nr(int kunde_nr) {
        this.kunde_nr = kunde_nr;
    }

    public String getVorname() {
        return vorname;
    }

    public void setVorname(String vorname) {
        this.vorname = vorname;
    }

    public String getNachname() {
        return nachname;
    }

    public void setNachname(String nachname) {
        this.nachname = nachname;
    }

    public Adresse getAdresse() {
        return adresse;
    }

    public void setAdresse(Adresse adresse) {
        this.adresse = adresse;
    }

    public List<Auftrag> getKundenauftraege() {
        return kundenauftraege;
    }

    public void setKundenauftraege(List<Auftrag> kundenauftraege) {
        this.kundenauftraege = kundenauftraege;
    }

    public boolean addAuftrag(Auftrag a){
        return kundenauftraege.add(a);
    }

    public boolean removeAuftrag(Auftrag a){
        return kundenauftraege.remove(a);
    }

    @Override
    public String toString() {
        return "Kunde [kunde_nr=" + kunde_nr + ", vorname=" + vorname + ", nachname=" + nachname + ", adresse="
                + adresse + ", kundenauftraege=" + kundenauftraege + "]";
    }
}
