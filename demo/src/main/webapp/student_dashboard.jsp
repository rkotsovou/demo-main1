<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.demo.User" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<html>
<head>
    <title>Φοιτητής - Dashboard</title>
</head>
<body style="font-family:Arial; padding:30px;">

    <% User loggedUser = (User) session.getAttribute("loggedUser"); %>
    <h2>Καλωσήρθατε, <%= loggedUser.getName() %> <%= loggedUser.getSurname() %> (Φοιτητής)</h2>

    <form action="student?action=logout" method="POST">
        <input type="submit" value="Αποσύνδεση">
    </form>
    <hr>

    <h3>Πρόγραμμα Σπουδών & Μαθήματα ανά Εξάμηνο</h3>
    <table border="1" cellpadding="10" style="border-collapse:collapse; width:100%; max-width:800px;">
        <tr style="background-color:#e6f2ff;">
            <th>Εξάμηνο</th>
            <th>Όνομα Μαθήματος</th>
            <th>Διδάσκων Καθηγητής</th>
        </tr>

        <%
            List<Map<String, Object>> studentCourses = (List<Map<String, Object>>) request.getAttribute("studentCourses");
            if (studentCourses != null && !studentCourses.isEmpty()) {
                for (Map<String, Object> course : studentCourses) {
                    int semester = (Integer) course.get("semester");
                    String name = (String) course.get("course_name");
                    String prof = (String) course.get("professor_name");
                    if (prof == null || prof.trim().isEmpty()) {
                        prof = "<span style='color:orange;'>Δεν έχει οριστεί</span>";
                    }
        %>
                    <tr>
                        <td align="center"><strong><%= semester %>ο</strong></td>
                        <td><%= name %></td>
                        <td><%= prof %></td>
                    </tr>
        <%
                }
            } else {
        %>
                <tr>
                    <td colspan="3" style="color:red; text-align:center;">Δεν βρέθηκαν διαθέσιμα μαθήματα.</td>
                </tr>
        <% } %>
    </table>

</body>
</html>