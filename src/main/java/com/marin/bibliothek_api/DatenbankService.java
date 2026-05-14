package com.marin.bibliothek_api;

import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

@Service
public class DatenbankService {

    private static final String URL = "jdbc:sqlite:bibliothek-api.db";

    public DatenbankService() {
        tabelleErstellen();
    }

    public ArrayList<Medium> alleMedienLaden() {

        ArrayList<Medium> medien = new ArrayList<>();

        String sql = "SELECT * FROM medien";

        try (
                Connection connection = DriverManager.getConnection(URL);
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(sql)
        ) {

            while (resultSet.next()) {

                String titel = resultSet.getString("titel");
                int jahr = resultSet.getInt("jahr");

                boolean ausgeliehen =
                        resultSet.getBoolean("ausgeliehen");

                String typ =
                        resultSet.getString("typ");

                Medium medium =
                        new Medium(titel, jahr);

                medium.setAusgeliehen(ausgeliehen);
                medium.setTyp(typ);

                medien.add(medium);
            }

        } catch (Exception e) {
            System.out.println("Fehler beim Laden der Medien.");
            e.printStackTrace();
        }

        return medien;
    }

    private void tabelleErstellen() {

        String sql = """
        CREATE TABLE IF NOT EXISTS medien (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            titel TEXT NOT NULL,
            jahr INTEGER NOT NULL,
            ausgeliehen INTEGER NOT NULL,
            typ TEXT NOT NULL
        );
        """;

        try (
                Connection connection = DriverManager.getConnection(URL);
                Statement statement = connection.createStatement()
        ) {

            statement.execute(sql);
            System.out.println("Datenbank-Tabelle wurde erstellt.");

        } catch (Exception e) {
            System.out.println("Fehler beim Erstellen der Datenbank-Tabelle.");
            e.printStackTrace();
        }
    }


    public void mediumSpeichern(Medium medium) {

        String sql =
                "INSERT INTO medien(titel, jahr, ausgeliehen, typ) VALUES(?, ?, ?, ?)";

        try (
                Connection connection =
                        DriverManager.getConnection(URL);

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, medium.getTitel());
            statement.setInt(2, medium.getJahr());
            statement.setBoolean(3, medium.isAusgeliehen());
            statement.setString(4, medium.getTyp());

            statement.executeUpdate();

            System.out.println("Medium wurde in SQLite gespeichert.");

        } catch (Exception e) {

            System.out.println("Fehler beim Speichern in SQLite.");
            e.printStackTrace();
        }
    }


    public boolean mediumLoeschen(String titel) {

        String sql = "DELETE FROM medien WHERE titel = ?";

        try (
                Connection connection = DriverManager.getConnection(URL);
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, titel);

            int geloeschteZeilen = statement.executeUpdate();

            return geloeschteZeilen > 0;

        } catch (Exception e) {
            System.out.println("Fehler beim Loeschen.");
            e.printStackTrace();
        }

        return false;
    }


    public boolean mediumAktualisieren(String alterTitel, Medium neuesMedium) {

        String sql =
                "UPDATE medien SET titel = ?, jahr = ? WHERE titel = ?";

        try (
                Connection connection = DriverManager.getConnection(URL);
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, neuesMedium.getTitel());
            statement.setInt(2, neuesMedium.getJahr());
            statement.setString(3, alterTitel);

            int geaenderteZeilen = statement.executeUpdate();

            return geaenderteZeilen > 0;

        } catch (Exception e) {
            System.out.println("Fehler beim Aktualisieren.");
            e.printStackTrace();
        }

        return false;
    }



    public boolean ausgeliehenStatusAendern(
            String titel,
            boolean ausgeliehen
    ) {

        String sql =
                "UPDATE medien SET ausgeliehen = ? WHERE titel = ?";

        try (
                Connection connection =
                        DriverManager.getConnection(URL);

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setBoolean(1, ausgeliehen);
            statement.setString(2, titel);

            int geaenderteZeilen =
                    statement.executeUpdate();

            return geaenderteZeilen > 0;

        } catch (Exception e) {

            System.out.println("Fehler beim Aendern des Status.");
            e.printStackTrace();
        }

        return false;
    }


    public ArrayList<Medium> medienSuchen(String suchTitel) {

        ArrayList<Medium> medien = new ArrayList<>();

        String sql = "SELECT * FROM medien WHERE titel LIKE ?";

        try (
                Connection connection = DriverManager.getConnection(URL);
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, "%" + suchTitel + "%");

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {

                String titel = resultSet.getString("titel");
                int jahr = resultSet.getInt("jahr");
                boolean ausgeliehen = resultSet.getBoolean("ausgeliehen");

                Medium medium = new Medium(titel, jahr);
                medium.setAusgeliehen(ausgeliehen);

                medien.add(medium);
            }

        } catch (Exception e) {
            System.out.println("Fehler beim Suchen.");
            e.printStackTrace();
        }

        return medien;
    }


}