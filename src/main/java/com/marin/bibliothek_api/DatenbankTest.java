package com.marin.bibliothek_api;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatenbankTest {

    public static void main(String[] args) {

        try {

            Connection connection =
                    DriverManager.getConnection(
                            "jdbc:sqlite:bibliothek.db"
                    );

            System.out.println("SQLite Verbindung erfolgreich!");

            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}