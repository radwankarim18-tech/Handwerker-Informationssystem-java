package de.oop3.awk.usecase.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import de.oop3.awk.model.Auftrag;
import de.oop3.awk.model.Einsatz;
import de.oop3.awk.usecase.IAuftragverwalter;

public class Auftragverwalter extends GenericDAO<Auftrag> implements IAuftragverwalter{

    IEinsatzVerwalter einsatzVerwalter = new EinsatzVerwalter();

    public Auftragverwalter(){
        super(Auftrag.class);
    }
    
    @Override
    public boolean auftragSpeichern(Auftrag a) {
        save(a);
        return true;
    }

    @Override
    public boolean deleteAuftrag(int auftrag_nr) {
        // Besser als return true da so wirklich gegeben wird ob true/false
        return delete(auftrag_nr, Auftrag.class);
    }

    @Override
    public List<Auftrag> ladeAlleAuftraegeVonKunde(int kdnr) {
        Map<String,Object> parameter = new HashMap<String,Object>();
        parameter.put("kdnr", kdnr);

        return findListResult(Auftrag.AUFTRAG_NAMED_QUERY, parameter);
    }

    @Override
    public Auftrag ladeAuftrag(int auftrag_nr) {
        return find(auftrag_nr);
    }

    @Override
    public List<Auftrag> findeAlleAuftraege() {
        return findAll();
    }

    @Override
    public void setStatusVonAuftrag(Auftrag auftrag) {
        auftrag.setStatus(true);
        einsatzVerwalter.alleEinsaetzeSpeichern(auftrag);
        // Status wird in DB aktualisiert
        update(auftrag);
    }

    @Override
    public double berechneKosten(Map<Auftrag, List<Einsatz>> gesamterAuftrag) {
        double gesamtKosten = 0.0;
        Auftrag auftrag = null;
        
        for (Map.Entry<Auftrag, List<Einsatz>> entry : gesamterAuftrag.entrySet()) {
            for (Einsatz einsatz : entry.getValue()) {
                auftrag = entry.getKey();
                auftrag.getAlleEinsaetze().add(einsatz);
                gesamtKosten +=  einsatz.getStunden() * einsatz.getStundenSatz();
            }
        }

        this.setStatusVonAuftrag(auftrag);

        return gesamtKosten;
    }

    @Override
    public Auftrag updateAuftrag(Auftrag auftrag) {
        return update(auftrag);
    }

    @Override
    public void setAbgerechnetVonAuftrag(Auftrag auftrag) {
        auftrag.setAbgerechnet(true);
        update(auftrag);
    }
    
}
