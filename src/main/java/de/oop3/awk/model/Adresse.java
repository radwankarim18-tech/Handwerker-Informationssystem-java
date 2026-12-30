package de.oop3.awk.model;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;

@Entity 
public class Adresse implements Serializable{
    @Id 
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "ADRESSENUMMER")
    @SequenceGenerator (name = "ADRESSENUMMER", sequenceName = "ADRESSENR", allocationSize = 1)
    private int adresse_nr;
    private String strasse;
    private int hausnummer;
    private int plz;
    private String ort;

    public Adresse(){}

    public Adresse(String strasse, int hausnummer, int plz, String ort) {
        this.strasse = strasse;
        this.hausnummer = hausnummer;
        this.plz = plz;
        this.ort = ort;
    }

    public int getAdresse_nr() {
        return adresse_nr;
    }

    public void setAdresse_nr(int adresse_nr) {
        this.adresse_nr = adresse_nr;
    }

    public String getStrasse() {
        return strasse;
    }

    public void setStrasse(String strasse) {
        this.strasse = strasse;
    }

    public int getHausnummer() {
        return hausnummer;
    }

    public void setHausnummer(int hausnummer) {
        this.hausnummer = hausnummer;
    }

    public int getPlz() {
        return plz;
    }

    public void setPlz(int plz) {
        this.plz = plz;
    }

    public String getOrt() {
        return ort;
    }

    public void setOrt(String ort) {
        this.ort = ort;
    }

    @Override
    public String toString() {
        return strasse + " " + hausnummer + ", "
                + plz + " " + ort;
    }

    
}
