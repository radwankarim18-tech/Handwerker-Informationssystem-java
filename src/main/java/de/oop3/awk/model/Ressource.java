package de.oop3.awk.model;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;

@Entity 
//NamedQuery(name = "Ressource.findeRessourcenVonAuftragNr",
            //ruft List von Auftrag der die gegebene Nummer hat
            // und von da nimmt es alle Ressourcen von diesem Auftrag
            //query = "select r from Auftrag a join a.alleRessourcen r where a.auftrag_nr = :anr")
public class Ressource implements Serializable{
    @Id 
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "RESSOURCENUMMER")
    @SequenceGenerator (name = "RESSOURCENUMMER", sequenceName = "RESSOURCENR", allocationSize = 1)
    private int ressource_nr;
    private String ressource_name;
    private String art;
    private double kostensatz;

    //public static final String RESSOURCE_NAMED_QUERY = "Ressource.findeRessourcenVonAuftragNr";

    public Ressource(){}

    public Ressource(String ressource_name, String art, double kostensatz) {
        this.ressource_name = ressource_name;
        this.art = art;
        this.kostensatz = kostensatz;
    }

    public int getRessource_nr() {
        return ressource_nr;
    }

    public void setRessource_nr(int ressource_nr) {
        this.ressource_nr = ressource_nr;
    }

    public String getRessource_name() {
        return ressource_name;
    }

    public void setRessource_name(String ressource_name) {
        this.ressource_name = ressource_name;
    }

    public String getArt() {
        return art;
    }

    public void setArt(String art) {
        this.art = art;
    }

    public double getKostensatz() {
        return kostensatz;
    }

    public void setKostensatz(double kostensatz) {
        this.kostensatz = kostensatz;
    }

    @Override
    public String toString() {
        return "Ressource [ressource_nr=" + ressource_nr + ", ressource_name=" + ressource_name + ", art=" + art
                + ", kostensatz=" + kostensatz + "]";
    }
}
