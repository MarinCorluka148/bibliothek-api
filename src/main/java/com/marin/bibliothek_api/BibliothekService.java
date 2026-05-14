package com.marin.bibliothek_api;

import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class BibliothekService {

    private ArrayList<Medium> medien = new ArrayList<>();
    private DatenbankService datenbankService;

    public BibliothekService(DatenbankService datenbankService) {
        this.datenbankService = datenbankService;

        medien.add(new Medium("Der Hobbit", 1937));
        medien.add(new Medium("Minecraft", 2011));
        medien.add(new Medium("Avatar", 2009));
    }

    public ArrayList<Medium> alleMedien() {
        return datenbankService.alleMedienLaden();
    }

    public Medium mediumHinzufuegen(Medium medium) {
        medien.add(medium);
        datenbankService.mediumSpeichern(medium);
        return medium;
    }

    public boolean mediumLoeschen(String titel) {
        return datenbankService.mediumLoeschen(titel);
    }

    public boolean mediumAktualisieren(String titel, Medium neuesMedium) {
        return datenbankService.mediumAktualisieren(titel, neuesMedium);
    }

    public boolean ausgeliehenStatusAendern(
            String titel,
            boolean ausgeliehen
    ) {

        return datenbankService
                .ausgeliehenStatusAendern(
                        titel,
                        ausgeliehen
                );
    }

    public ArrayList<Medium> medienSuchen(String titel) {
        return datenbankService.medienSuchen(titel);
    }
}