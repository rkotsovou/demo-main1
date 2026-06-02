package com.example.demo.servlets;

import com.example.demo.User;
import com.example.demo.UserDAO;
import com.example.demo.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet(name = "SecretaryServlet", value = "/secretary")
public class SecretaryServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User loggedUser = (User) session.getAttribute("loggedUser");

        // 1. ΕΛΕΓΧΟΣ ΑΣΦΑΛΕΙΑΣ (Μόνο usernames που ξεκινάνε με secret και έχουν αριθμό)
        boolean isValidSecretary = false;
        if (loggedUser != null && loggedUser.getUsername() != null) {
            String username = loggedUser.getUsername().toLowerCase();
            if (username.matches("^secret\\d+$")) {
                isValidSecretary = true;
            }
        }

        if (!isValidSecretary) {
            // Αν υπάρχει συνδεδεμένος χρήστης αλλά ΔΕΝ είναι γραμματεία, στείλε μήνυμα
            if (loggedUser != null) {
                request.setAttribute("errorMessage", "Δεν έχετε δικαιώματα πρόσβασης στη σελίδα της Γραμματείας.");
            }

            // Προώθηση στο login.jsp
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        // 2. ΑΝΑΚΤΗΣΗ ΜΑΘΗΜΑΤΩΝ ΑΠΟ ΤΗ ΒΑΣΗ ΔΕΔΟΜΕΝΩΝ
        List<Map<String, Object>> courseList = new ArrayList<>();
        String query = "SELECT course_name, semester, professor_name FROM courses ORDER BY semester, course_name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Map<String, Object> course = new HashMap<>();
                course.put("course_name", rs.getString("course_name"));
                course.put("semester", rs.getInt("semester"));
                course.put("professor_name", rs.getString("professor_name"));
                courseList.add(course);
            }
        } catch (SQLException e) {
            request.setAttribute("dbError", "Σφάλμα βάσης: " + e.getMessage());
        }

        // Στέλνουμε τη λίστα μαθημάτων στο JSP
        request.setAttribute("courseList", courseList);

        // Προώθηση της αίτησης στο δυναμικό αρχείο dashboard.jsp
        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        String action = request.getParameter("action");

        // ΔΙΑΧΕΙΡΙΣΗ LOGIN
        if ("login".equals(action)) {
            String user = request.getParameter("username");
            String pass = request.getParameter("password");
            String dept = request.getParameter("department");

            User u = userDAO.loginUser(user, pass, dept);

            if (u != null && u.getLogedIn()) {
                session.setAttribute("loggedUser", u);
                response.sendRedirect(request.getContextPath() + "/secretary");
            } else {
                request.setAttribute("errorMessage", "Λάθος στοιχεία σύνδεσης ή δεν έχετε δικαιώματα Γραμματείας.");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            }
        }

        // ΔΙΑΧΕΙΡΙΣΗ ΑΝΑΘΕΣΗΣ ΜΑΘΗΜΑΤΟΣ
        else if ("assign".equals(action)) {
            String courseName = request.getParameter("courseName");
            String profName = request.getParameter("professorName");

            assignProfessorToCourse(courseName, profName);
            response.sendRedirect(request.getContextPath() + "/secretary");
        }

        // ΔΙΑΧΕΙΡΙΣΗ LOGOUT
        else if ("logout".equals(action)) {
            User loggedUser = (User) session.getAttribute("loggedUser");
            if (loggedUser != null) {
                loggedUser.logOut();
            }
            session.invalidate();
            response.sendRedirect(request.getContextPath() + "/secretary");
        }
    }

    private boolean assignProfessorToCourse(String courseName, String professorName) {
        String query = "UPDATE courses SET professor_name = ? WHERE course_name = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, professorName);
            stmt.setString(2, courseName);

            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.err.println("Σφάλμα κατά την ανάθεση καθηγητή: " + e.getMessage());
            return false;
        }
    }
}