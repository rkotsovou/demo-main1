package com.example.demo.servlets;

import com.example.demo.User;
import com.example.demo.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "StudentServlet", value = "/student")
public class StudentServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    // ΕΔΩ ΜΠΗΚΕ Η ΝΕΑ ΔΙΟΡΘΩΜΕΝΗ DOGET ΜΕ ΤΗΝ ΑΝΑΚΤΗΣΗ ΜΑΘΗΜΑΤΩΝ ΚΑΙ ΤΟ ΜΗΝΥΜΑ ΛΑΘΟΥΣ
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User loggedUser = (User) session.getAttribute("loggedUser");

        // ΕΛΕΓΧΟΣ ΑΣΦΑΛΕΙΑΣ
        boolean isValidStudent = false;
        if (loggedUser != null && loggedUser.getUsername() != null) {
            String username = loggedUser.getUsername().toLowerCase();
            if (username.matches("^stud\\d+$")) {
                isValidStudent = true;
            }
        }

        if (!isValidStudent) {
            if (loggedUser != null) {
                request.setAttribute("errorMessage", "Δεν έχετε δικαιώματα πρόσβασης στη σελίδα των Φοιτητών ή το username είναι λάθος.");
                session.invalidate();
            }
            request.getRequestDispatcher("/student_login.jsp").forward(request, response);
            return;
        }

        // ΑΝΑΚΤΗΣΗ ΜΑΘΗΜΑΤΩΝ ΤΟΥ ΕΞΑΜΗΝΟΥ ΑΠΟ ΤΗ ΒΑΣΗ
        java.util.List<java.util.Map<String, Object>> studentCourses = new java.util.ArrayList<>();
        String query = "SELECT course_name, semester, professor_name FROM courses ORDER BY semester, course_name";

        try (java.sql.Connection conn = com.example.demo.DBConnection.getConnection();
             java.sql.PreparedStatement stmt = conn.prepareStatement(query);
             java.sql.ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                java.util.Map<String, Object> course = new java.util.HashMap<>();
                course.put("course_name", rs.getString("course_name"));
                course.put("semester", rs.getInt("semester"));
                course.put("professor_name", rs.getString("professor_name"));
                studentCourses.add(course);
            }
        } catch (java.sql.SQLException e) {
            System.err.println("Σφάλμα κατά την ανάκτηση μαθημάτων φοιτητή: " + e.getMessage());
        }

        // Στέλνουμε τη λίστα στο JSP
        request.setAttribute("studentCourses", studentCourses);
        request.getRequestDispatcher("/student_dashboard.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        String action = request.getParameter("action");

        if ("login".equals(action)) {
            String user = request.getParameter("username");
            String pass = request.getParameter("password");
            String dept = request.getParameter("department");

            User u = userDAO.loginUser(user, pass, dept);

            if (u != null && u.getLogedIn()) {
                session.setAttribute("loggedUser", u);
                response.sendRedirect(request.getContextPath() + "/student");
            } else {
                request.setAttribute("errorMessage", "Λάθος στοιχεία σύνδεσης ή δεν είστε εγγεγραμμένος Φοιτητής.");
                request.getRequestDispatcher("/student_login.jsp").forward(request, response);
            }
        }
        else if ("logout".equals(action)) {
            User loggedUser = (User) session.getAttribute("loggedUser");
            if (loggedUser != null) {
                loggedUser.logOut();
            }
            session.invalidate();
            response.sendRedirect(request.getContextPath() + "/student");
        }
    }
}