package com.marin.bibliothek_api;

//Klasse Medium ist die Datenstruktur, die REST API zurückschickt.
// Statt einfachen Text return "Hallo Bibliothek API!"; kann man jetzt echte Objekte/Daten zurückschicken
public class Medium {

    public void setTitel(String titel) {
        this.titel = titel;
    }

    public void setJahr(int jahr) {
        this.jahr = jahr;
    }

    private String titel;
    private int jahr;

    public Medium(String titel, int jahr) {
        this.titel = titel;
        this.jahr = jahr;
    }

    public String getTitel() {
        return titel;
    }

    public int getJahr() {
        return jahr;
    }
}
