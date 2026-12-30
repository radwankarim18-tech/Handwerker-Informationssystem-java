package de.oop3.awk.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;

// Pro Auftrag und Ressource muss man sich merken: 
// wie viele Stunden und zu welchem Stundensatz. 
// Das passt weder in Auftrag noch in Ressource, 
// weil eine Ressource in vielen Aufträgen vorkommt. 
// Deshalb braucht man eine neue Klasse
@Entity
@NamedQuery(name = "Einsatz.findeEinsaetzeVonAuftrag", query = "select e from Auftrag a join a.alleEinsaetze e where a.auftrag_nr = :anr")
public class Einsatz {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "EINSATZNUMMER")
    @SequenceGenerator(name = "EINSATZNUMMER", sequenceName = "EINSATZNR", allocationSize = 1)
    private int id;
    @ManyToOne
    private Ressource ressource;
    private double stunden;
    private double stundenSatz;

    public static final String EINSATZ_NAMEDQUERY = "Einsatz.findeEinsaetzeVonAuftrag";

    public Einsatz(Ressource ressource, double stunden, double stundenSatz) {
        this.ressource = ressource;
        this.stunden = stunden;
        this.stundenSatz = stundenSatz;
    }

    public Einsatz() {
    }

    public Ressource getRessource() {
        return ressource;
    }

    public int getId(){
        return id;
    }

    public void setRessource(Ressource ressource) {
        this.ressource = ressource;
    }

    public double getStunden() {
        return stunden;
    }

    public void setStunden(double stunden) {
        this.stunden = stunden;
    }

    public double getStundenSatz() {
        return stundenSatz;
    }

    public void setStundenSatz(double stundenSatz) {
        this.stundenSatz = stundenSatz;
    }

}
