package se.iths.jacob.labb2.model;

public class Passerkort {
    private int kortId;
    private String kortnummer;

    public Passerkort(int kortId, String kortnummer) {
        this.kortId = kortId;
        this.kortnummer = kortnummer;
    }

    public int getKortId() {
        return kortId;
    }

    public String getKortnummer() {
        return kortnummer;
    }

    @Override
    public String toString() {
        return kortnummer;
    }
}