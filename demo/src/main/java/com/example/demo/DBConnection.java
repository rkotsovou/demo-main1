package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Το URL που δείχνει στον τοπικό server και τη βάση university_db που φτιάξαμε
    private static final String URL = "jdbc:postgresql://localhost:5432/university_db";

    // Το default username της PostgreSQL
    private static final String USER = "postgres";

    // ΚΩΔΙΚΟ ΠΟΥ ΟΡΙΣΑ ΚΑΤΑ ΤΗΝ ΕΓΚΑΤΑΣΤΑΣΗ ΤΗΣ POSTGRESQL
    private static final String PASSWORD = "postgres";

    public static Connection getConnection() throws SQLException {
        try {
            // Φορτώνει τον driver της PostgreSQL στη μνήμη
            Class.forName("org.postgresql.Driver");
            // Επιστρέφει την ενεργή σύνδεση
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("PostgreSQL Driver not found!", e);
        }
    }
}