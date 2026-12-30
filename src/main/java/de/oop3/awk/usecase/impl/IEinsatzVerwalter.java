package de.oop3.awk.usecase.impl;

import java.util.List;

import de.oop3.awk.model.Auftrag;
import de.oop3.awk.model.Einsatz;

public interface IEinsatzVerwalter {
    public boolean einsatzSpeichern(Einsatz e);
    public void alleEinsaetzeSpeichern(Auftrag auftrag);
    public List<Einsatz> ladeAlleEinsaetzeVonAuftrag(int auftrag_nr);
    public boolean deleteEinsatz(Einsatz e);
    
}
