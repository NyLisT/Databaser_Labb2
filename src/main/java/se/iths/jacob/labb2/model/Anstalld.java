package se.iths.jacob.labb2.model;

public class Anstalld {
    private int anstalldId;
    private String fornamn;
    private String efternamn;
    private Avdelning avdelning;
    private Passerkort passerkort;

    public Anstalld(int anstalldId, String fornamn, String efternamn, Avdelning avdelning, Passerkort passerkort) {
        this.anstalldId = anstalldId;
        this.fornamn = fornamn;
        this.efternamn = efternamn;
        this.avdelning = avdelning;
        this.passerkort = passerkort;
    }

    public String getFulltNamn() {
        return fornamn + " " + efternamn;
    }

    public Avdelning getAvdelning() {
        return avdelning;
    }

    public Passerkort getPasserkort() {
        return passerkort;
    }

    public void skrivUtInfo() {
        String kortInfo = (passerkort != null) ? passerkort.getKortnummer() : "Inget passerkort";
        System.out.println("Anställd: " + getFulltNamn() +
                " | Avdelning: " + avdelning.getAvdelningsnamn() +
                " | Passerkort: " + kortInfo);
    }
}
