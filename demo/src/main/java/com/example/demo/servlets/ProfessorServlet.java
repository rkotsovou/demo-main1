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

@WebServlet(name = "ProfessorServlet", value = "/professor")
public class ProfessorServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User loggedUser = (User) session.getAttribute("loggedUser");

        // ΕΛΕΓΧΟΣ ΑΣΦΑΛΕΙΑΣ
        boolean isValidProfessor = false;
        if (loggedUser != null && loggedUser.getUsername() != null) {
            String username = loggedUser.getUsername().toLowerCase();
            if (username.matches("^prof\\d+$")) {
                isValidProfessor = true;
            }
        }

        if (!isValidProfessor) {
            if (loggedUser != null) {
                request.setAttribute("errorMessage", "Δεν έχετε δικαιώματα πρόσβασης στη σελίδα των Καθηγητών ή το username είναι λάθος.");
                session.invalidate();
            }
            request.getRequestDispatcher("/professor_login.jsp").forward(request, response);
            return;
        }

        // ΑΝΑΚΤΗΣΗ ΜΑΘΗΜΑΤΩΝ ΠΟΥ ΔΙΔΑΣΚΕΙ Ο ΣΥΓΚΕΚΡΙΜΕΝΟΣ ΚΑΘΗΓΗΤΗΣ
        java.util.List<java.util.Map<String, Object>> professorCourses = new java.util.ArrayList<>();

        // Φιλτράρουμε στη βάση με το Name και Surname του συνδεδεμένου καθηγητή
        String fullProfName = loggedUser.getName() + " " + loggedUser.getSurname();
        String query = "SELECT course_name, semester FROM courses WHERE professor_name = ? ORDER BY semester, course_name";

        try (java.sql.Connection conn = com.example.demo.DBConnection.getConnection();
             java.sql.PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, fullProfName);

            try (java.sql.ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    java.util.Map<String, Object> course = new java.util.HashMap<>();
                    course.put("course_name", rs.getString("course_name"));
                    course.put("semester", rs.getInt("semester"));
                    professorCourses.add(course);
                }
            }
        } catch (java.sql.SQLException e) {
            System.err.println("Σφάλμα κατά την ανάκτηση μαθημάτων καθηγητή: " + e.getMessage());
        }

        // Στέλνουμε τη λίστα στο JSP του καθηγητή
        request.setAttribute("professorCourses", professorCourses);
        request.getRequestDispatcher("/professor_dashboard.jsp").forward(request, response);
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
                response.sendRedirect(request.getContextPath() + "/professor");
            } else {
                request.setAttribute("errorMessage", "Λάθος στοιχεία σύνδεσης ή δεν είστε εγγεγραμμένος Καθηγητής.");
                request.getRequestDispatcher("/professor_login.jsp").forward(request, response);
            }
        }
        else if ("logout".equals(action)) {
            User loggedUser = (User) session.getAttribute("loggedUser");
            if (loggedUser != null) {
                loggedUser.logOut();
            }
            session.invalidate();
            response.sendRedirect(request.getContextPath() + "/professor");
        }
    }
}