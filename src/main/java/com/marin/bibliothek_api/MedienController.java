package com.marin.bibliothek_api;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
public class MedienController {

    private BibliothekService bibliothekService;

    public MedienController(BibliothekService bibliothekService) {
        this.bibliothekService = bibliothekService;
    }

    @GetMapping("/medien")
    public ArrayList<Medium> medienAnzeigen() {
        return bibliothekService.alleMedien();
    }

    @PostMapping("/medien")
    public Medium mediumHinzufuegen(@RequestBody Medium medium) {
        return bibliothekService.mediumHinzufuegen(medium);
    }

    @DeleteMapping("/medien/{titel}")
    public String mediumLoeschen(@PathVariable String titel) {
        boolean geloescht = bibliothekService.mediumLoeschen(titel);

        if (geloescht) {
            return "Medium wurde geloescht: " + titel;
        } else {
            return "Kein Medium gefunden mit Titel: " + titel;
        }
    }

    @PutMapping("/medien/{titel}")
    public String mediumAktualisieren(
            @PathVariable String titel,
            @RequestBody Medium neuesMedium
    ) {
        boolean aktualisiert = bibliothekService.mediumAktualisieren(
                titel,
                neuesMedium
        );

        if (aktualisiert) {
            return "Medium wurde aktualisiert: " + titel;
        } else {
            return "Kein Medium gefunden mit Titel: " + titel;
        }
    }

    @PutMapping("/medien/{titel}/ausleihen")
    public String mediumAusleihen(
            @PathVariable String titel
    ) {

        boolean erfolgreich =
                bibliothekService
                        .ausgeliehenStatusAendern(
                                titel,
                                true
                        );

        if (erfolgreich) {
            return "Medium ausgeliehen: " + titel;
        }

        return "Medium nicht gefunden.";
    }

    @PutMapping("/medien/{titel}/zurueckgeben")
    public String mediumZurueckgeben(
            @PathVariable String titel
    ) {

        boolean erfolgreich =
                bibliothekService
                        .ausgeliehenStatusAendern(
                                titel,
                                false
                        );

        if (erfolgreich) {
            return "Medium zurueckgegeben: " + titel;
        }

        return "Medium nicht gefunden.";
    }

    @GetMapping("/medien/suche/{titel}")
    public ArrayList<Medium> medienSuchen(@PathVariable String titel) {
        return bibliothekService.medienSuchen(titel);
    }

}
