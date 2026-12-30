package de.oop3.awk.usecase;

import java.util.List;
import java.util.Map;

import de.oop3.awk.model.Auftrag;
import de.oop3.awk.model.Einsatz;

public interface IAuftragverwalter {
    public boolean auftragSpeichern(Auftrag a);
    public boolean deleteAuftrag(int auftrag_nr);
    public List<Auftrag> ladeAlleAuftraegeVonKunde(int kdnr);
    public Auftrag ladeAuftrag(int auftrag_nr);
    public List<Auftrag> findeAlleAuftraege();
    public void setStatusVonAuftrag(Auftrag auftrag);
    public void setAbgerechnetVonAuftrag(Auftrag auftrag);
    public double berechneKosten(Map<Auftrag, List<Einsatz>> gesamterAuftrag);
    public Auftrag updateAuftrag(Auftrag auftrag);

}
