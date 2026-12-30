import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;

import de.oop3.awk.model.Auftrag;
import de.oop3.awk.usecase.IAuftragverwalter;
import de.oop3.awk.usecase.impl.Auftragverwalter;

public class TestAWF5 {

    IAuftragverwalter avw = new Auftragverwalter();

    @Test
    public void testArrayListMitStream() {
        List<Auftrag> gefilterteAuftraege = avw.findeAlleAuftraege()
                .stream()
                .filter(a -> a.getStatus() == true && a.getAbgerechnet() == false)
                .collect(Collectors.toList());

        List<Auftrag> alleAuftraege = avw.findeAlleAuftraege();

        /*
         * for (Auftrag auftrag : alleAuftraege) {
         * System.out.println(auftrag.getAuftrag_nr() + " " + auftrag.getAbgerechnet() +
         * " " + auftrag.getStatus());
         * }
         */

        alleAuftraege.forEach(
                auftrag -> System.out.println(
                        auftrag.getAuftrag_nr() + " " +
                                auftrag.getAbgerechnet() + " " + auftrag.getStatus()));

        System.out.println();
        System.out.println("Gefilterte Aufträge:");
        System.out.println();

        /*
         * for (Auftrag auftrag : gefilterteAuftraege) {
         * System.out.println(auftrag.getAuftrag_nr() + " " + auftrag.getAbgerechnet() +
         * " " + auftrag.getStatus());
         * }
         */

        gefilterteAuftraege.forEach(auftrag -> System.out
                .println(auftrag.getAuftrag_nr() + " " + auftrag.getAbgerechnet() + " " + auftrag.getStatus()));
    }
}
