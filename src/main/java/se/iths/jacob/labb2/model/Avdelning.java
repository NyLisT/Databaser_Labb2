package se.iths.jacob.labb2.model;

public class Avdelning {
    private int avdelningId;
    private String avdelningsnamn;

    public Avdelning(int avdelningId, String avdelningsnamn) {
        this.avdelningId = avdelningId;
        this.avdelningsnamn = avdelningsnamn;
    }

    public int getAvdelningId() {
        return avdelningId;
    }

    public String getAvdelningsnamn() {
        return avdelningsnamn;
    }

    @Override
    public String toString() {
        return avdelningsnamn;
    }
}
