package de.oop3.awk.usecase;

import java.util.List;

import de.oop3.awk.model.Ressource;

public interface IRessourcenVerwalter {
    public boolean ressourceSpeichern(Ressource r);
    public boolean deleteRessource(Ressource r);
    //public List<Ressource> ladeAlleRessourcenVonAuftrag(int auftrag_nr);
    public Ressource ladeRessource(int ressource_nr);
    public List<Ressource> findeAlleRessourcen();
}
