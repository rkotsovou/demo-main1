package com.example.demo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    // Μέθοδος για τη σύνδεση χρήστη. Επιστρέφει το αντικείμενο User αν τα στοιχεία είναι σωστά.
    public User loginUser(String username, String password, String department) {
        String query = "SELECT * FROM users WHERE username = ? AND password = ? AND department = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, department);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    // Δημιουργία του χρήστη με τα πλήρη στοιχεία από τη βάση
                    User user = new User(
                            rs.getInt("user_id"),
                            rs.getString("username"),
                            rs.getString("name"),
                            rs.getString("surname"),
                            rs.getString("department"),
                            rs.getString("password"),
                            rs.getString("mail"),
                            rs.getString("role")
                    );

                    user.logIn();
                    return user;
                }
            }
        } catch (SQLException e) {
            System.err.println("Σφάλμα κατά τη σύνδεση: " + e.getMessage());
        }

        return null; // Επιστρέφει null αν δεν βρεθεί ο χρήστης
    }
}