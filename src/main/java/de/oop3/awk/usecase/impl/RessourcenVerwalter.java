package de.oop3.awk.usecase.impl;

import java.util.List;

import de.oop3.awk.model.Ressource;
import de.oop3.awk.usecase.IRessourcenVerwalter;

public class RessourcenVerwalter extends GenericDAO<Ressource> implements IRessourcenVerwalter{

    public RessourcenVerwalter(){
        super(Ressource.class);
    }
    
    @Override
    public boolean ressourceSpeichern(Ressource r) {
        save(r);
        return true;
    }

    @Override
    public boolean deleteRessource(Ressource r) {
        return delete(r.getRessource_nr(), Ressource.class);
    }

/*  @Override
    public List<Ressource> ladeAlleRessourcenVonAuftrag(int auftrag_nr) {
        Map<String,Object> parameter = new HashMap<>();
        parameter.put("anr", auftrag_nr);
        return findListResult(Ressource.RESSOURCE_NAMED_QUERY, parameter);
    } */

    @Override
    public Ressource ladeRessource(int ressource_nr) {
        return find(ressource_nr);
    }

    @Override
    public List<Ressource> findeAlleRessourcen() {
        return findAll();
    }
    
}
