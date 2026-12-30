package de.oop3.awk.usecase.impl;

import java.util.List;

import de.oop3.awk.model.Auftrag;
import de.oop3.awk.model.Kunde;
import de.oop3.awk.usecase.IKundenverwalter;

public class Kundenverwalter extends GenericDAO<Kunde> implements IKundenverwalter{

    public Kundenverwalter(){
        super(Kunde.class);
    }

    @Override
    public boolean kundeSpeichern(Kunde k) {
        save(k);
        return true;
    }
    
    @Override
    public boolean deleteKunde(Kunde k) {
        return delete(k.getKunde_nr(), Kunde.class);
    }

    @Override
    public Kunde ladeKunde(int kdnr) {
        return find(kdnr);
    }

    @Override
    public List<Kunde> ladeAlleKunden() {
        return findAll();
    }

    @Override
    public Kunde updateKunde(Kunde k) {
        return update(k);

    }

    @Override
    public void addAuftrag(Kunde k, Auftrag a) {
        k.addAuftrag(a);
    }
    
}
