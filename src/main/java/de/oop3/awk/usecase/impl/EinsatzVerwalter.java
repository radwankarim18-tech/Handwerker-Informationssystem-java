package de.oop3.awk.usecase.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import de.oop3.awk.model.Auftrag;
import de.oop3.awk.model.Einsatz;

public class EinsatzVerwalter extends GenericDAO<Einsatz> implements IEinsatzVerwalter{

    public EinsatzVerwalter(){
        super(Einsatz.class);
    }

    @Override
    public boolean einsatzSpeichern(Einsatz e) {
        save(e);
        return true;
    }

    @Override
    public void alleEinsaetzeSpeichern(Auftrag auftrag) {
        for (Einsatz einsatz : auftrag.getAlleEinsaetze()) {
            save(einsatz);
        }
    }

    @Override
    public List<Einsatz> ladeAlleEinsaetzeVonAuftrag(int auftrag_nr) {
        Map<String, Object> parameter = new HashMap<String, Object>();
        parameter.put("anr", auftrag_nr);
        return findListResult(Einsatz.EINSATZ_NAMEDQUERY, parameter);
    }

    @Override
    public boolean deleteEinsatz(Einsatz e) {
        return delete(e.getId(), Einsatz.class);
    }
    
}
