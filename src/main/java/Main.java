import se.iths.jacob.labb2.model.Anstalld;
import se.iths.jacob.labb2.model.Avdelning;
import se.iths.jacob.labb2.model.Passerkort;

static void main() {
    Avdelning it = new Avdelning(1, "IT");
    Avdelning ekonomi = new Avdelning(2, "Ekonomi");
    Avdelning hr = new Avdelning(3, "HR");
    Avdelning marknad = new Avdelning(4, "Marknad");


    Passerkort kort1 = new Passerkort(1, "PK-1001");
    Passerkort kort2 = new Passerkort(2, "PK-1002");
    Passerkort kort3 = new Passerkort(3, "PK-1003");


    List<Anstalld> anstallda = new ArrayList<>();
    anstallda.add(new Anstalld(101, "Anna", "Andersson", it, kort1));
    anstallda.add(new Anstalld(102, "Erik", "Eriksson", it, kort2));
    anstallda.add(new Anstalld(103, "Maria", "Nilsson", ekonomi, kort3));
    anstallda.add(new Anstalld(104, "Johan", "Svensson", hr, null));
    anstallda.add(new Anstalld(105, "Sara", "Lindqvist", it, null));


    IO.println("LISTA ÖVER ANSTÄLLDA:");
    for (Anstalld a : anstallda) {
        a.skrivUtInfo();
    }
}
