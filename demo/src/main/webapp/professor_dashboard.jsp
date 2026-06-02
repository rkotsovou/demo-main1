<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.demo.User" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<html>
<head>
    <title>Καθηγητής - Dashboard</title>
</head>
<body style="font-family:Arial; padding:30px;">

    <% User loggedUser = (User) session.getAttribute("loggedUser"); %>
    <h2>Καλωσήρθατε, κ. <%= loggedUser.getName() %> <%= loggedUser.getSurname() %> (Καθηγητής)</h2>

    <form action="professor?action=logout" method="POST">
        <input type="submit" value="Αποσύνδεση">
    </form>
    <hr>

    <h3>Τα Μαθήματά μου για Φέτος</h3>
    <table border="1" cellpadding="10" style="border-collapse:collapse; width:100%; max-width:600px;">
        <tr style="background-color:#f9f9f9;">
            <th>Εξάμηνο</th>
            <th>Όνομα Αντεθειμένου Μαθήματος</th>
        </tr>

        <%
            List<Map<String, Object>> professorCourses = (List<Map<String, Object>>) request.getAttribute("professorCourses");
            if (professorCourses != null && !professorCourses.isEmpty()) {
                for (Map<String, Object> course : professorCourses) {
                    int semester = (Integer) course.get("semester");
                    String name = (String) course.get("course_name");
        %>
                    <tr>
                        <td align="center"><strong><%= semester %>ο Εξάμηνο</strong></td>
                        <td><%= name %></td>
                    </tr>
        <%
                }
            } else {
        %>
                <tr>
                    <td colspan="2" style="color:red; text-align:center; font-style:italic;">
                        Δεν σας έχει ανατεθεί ακόμα κάποιο μάθημα από τη Γραμματεία.
                    </td>
                </tr>
        <% } %>
    </table>

</body>
</html>