package de.oop3.awk.usecase;

import java.util.List;

import de.oop3.awk.model.Auftrag;
import de.oop3.awk.model.Kunde;

public interface IKundenverwalter {
    public boolean kundeSpeichern(Kunde k);
    public boolean deleteKunde(Kunde k);
    public Kunde ladeKunde(int kdnr);
    public List<Kunde> ladeAlleKunden();
    public Kunde updateKunde(Kunde k);
    public void addAuftrag(Kunde k, Auftrag a);
}
