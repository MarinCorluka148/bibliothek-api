package com.marin.bibliothek_api;

public class Medium {

    private String titel;
    private int jahr;
    private boolean ausgeliehen;
    private String typ;

    public Medium() {
    }

    public Medium(String titel, int jahr) {
        this.titel = titel;
        this.jahr = jahr;
        this.ausgeliehen = false;
        this.typ = "Medium";
    }

    public String getTitel() {
        return titel;
    }

    public void setTitel(String titel) {
        this.titel = titel;
    }

    public int getJahr() {
        return jahr;
    }

    public void setJahr(int jahr) {
        this.jahr = jahr;
    }

    public boolean isAusgeliehen() {
        return ausgeliehen;
    }

    public void setAusgeliehen(boolean ausgeliehen) {
        this.ausgeliehen = ausgeliehen;
    }

    public String getTyp() {
        return typ;
    }

    public void setTyp(String typ) {
        this.typ = typ;
    }
}
