<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.demo.User" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<html>
<head>
    <title>Γραμματεία - Dashboard</title>
</head>
<body style="font-family:Arial; padding:30px;">

    <%-- Ανάκτηση του συνδεδεμένου χρήστη --%>
    <% User loggedUser = (User) session.getAttribute("loggedUser"); %>
    <h2>Καλωσήρθατε, <%= loggedUser.getName() %> <%= loggedUser.getSurname() %> (Γραμματεία)</h2>

    <form action="secretary?action=logout" method="POST">
        <input type="submit" value="Αποσύνδεση">
    </form>
    <hr>

    <h3>Λίστα Μαθημάτων και Υπεύθυνων Καθηγητών</h3>
    <table border="1" cellpadding="10" style="border-collapse:collapse;">
        <tr style="background-color:#f2f2f2;">
            <th>Όνομα Μαθήματος</th>
            <th>Εξάμηνο</th>
            <th>Υπεύθυνος Καθηγητής</th>
        </tr>

        <%-- Ανάκτηση και δυναμική προβολή της λίστας μαθημάτων από το Servlet --%>
        <%
            List<Map<String, Object>> courseList = (List<Map<String, Object>>) request.getAttribute("courseList");
            if (courseList != null) {
                for (Map<String, Object> course : courseList) {
                    String name = (String) course.get("course_name");
                    int semester = (Integer) course.get("semester");
                    String prof = (String) course.get("professor_name");
                    if (prof == null || prof.trim().isEmpty()) {
                        prof = "<span style='color:red;'>Δεν έχει ανατεθεί</span>";
                    }
        %>
                    <tr>
                        <td><%= name %></td>
                        <td><%= semester %></td>
                        <td><%= prof %></td>
                    </tr>
        <%
                }
            }
        %>
    </table>

    <br><hr>

    <h3>Ανάθεση Μαθήματος σε Καθηγητή</h3>
    <form action="secretary?action=assign" method="POST">
        Όνομα Μαθήματος (ακριβές): <input type="text" name="courseName" required><br><br>
        Ονοματεπώνυμο Καθηγητή: <input type="text" name="professorName" required><br><br>
        <input type="submit" value="Υποβολή Ανάθεσης">
    </form>

</body>
</html>