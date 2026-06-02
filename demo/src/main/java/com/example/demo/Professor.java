package com.example.demo;

import java.util.*;
public class Professor extends User{
    private List<String> taughtCourses= new ArrayList<>();
    private float salary;
    private List<Grades> gradesList = new ArrayList<>();

    //Default constructor που καλεί τον constructor της com.example.demo.User
    public Professor(){
        super();
    }

    public Professor(String username, String name, String surname, String department, String password, String mail, float salary){
        super(username, name, surname, department, password, mail, "PROFESSOR");
        this.salary = salary;
    }

    public List<String> getTaughtCourses() {
        return taughtCourses;
    }

    public void setTaughtCourses (List<String> cour) {
        taughtCourses = cour;
    }

    public float getsalary() {
        return salary;
    }

    public void setsalary(float sal) {
        salary = sal;
    }

    //Εμφανίζει μήνυμα για καταχώρηση βαθμού
    public void setGrade() {
        System.out.println("Ο καθηγητής " + getName() + " καταχώρισε βαθμολογία.");
    }

    //Προβολή βαθμών
    public void viewGrades() {
        System.out.println("Ο καθηγητής " + getName() + " βλέπει βαθμολογίες των μαθημάτων του.");
    }

    //Login, έλεγχος αν υπάρχουν σωστά στοιχεία και επιστρέφει τον καθηγητή
    public Professor logIn(String username, String password, String department, List<Professor> tempList){
        Professor tempProfessor = null;
        //Ψάχνει αν υπάρχει στη λίστα καθηγητών
        for (Professor p : tempList) {
            if (p.getUsername().equals(username) && p.getPassword().equals(password) && p.getDepartment().equals(department)) {
                tempProfessor = p;
                break;
            }
        }
        //Αν βρεθεί κάνει login και επιστρέφει το αντικείμενο
        if (tempProfessor != null) {
            tempProfessor.logIn();
            return tempProfessor;
        }else{
            //Αν δεν βρεθεί
            return null;
        }

    }

    //Επιστρέφει ποια μαθήματα έχουν αυτόν τον καθηγητή
    public List<Courses> getMyCourses(List<Courses> totalCourses) {
        List<Courses> myCourses = new ArrayList<>();

        String fullName = (this.getName() + " " + this.getSurname()).toUpperCase();

        for (Courses c : totalCourses) {
            if (c.getProfessorName() != null &&
                    c.getProfessorName().toUpperCase().equals(fullName)) {
                myCourses.add(c);
            }
        }

        return myCourses;
    }

    //Καταχώρηση βαθμών σε φοιτητές
    public void setGradeToStudent(List<Courses> totalCourses) {
        Scanner input = new Scanner(System.in);

        //Παίρνει τα μαθήματα του καθηγητή
        List<Courses> myCourses = getMyCourses(totalCourses);

        if (myCourses.isEmpty()) {
            System.out.println("Δεν υπάρχουν μαθήματα ανατεθειμένα στον καθηγητή " + getName() + ".");
            return;
        }

        boolean continueCourses = true;

        //Επιλογή μαθήματος
        while (continueCourses) {
            System.out.println("\n===== ΜΑΘΗΜΑΤΑ =====");
            for (int i = 0; i < myCourses.size(); i++) {
                System.out.println((i + 1) + ". " + myCourses.get(i).getCourseName());
            }

            System.out.println("Επιλέξτε αριθμό μαθήματος για καταχώριση βαθμολογίας:");
            int courseChoice;

            try {
                courseChoice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Μη έγκυρη επιλογή.");
                continue;
            }

            //Έλεγχος ορίων
            if (courseChoice < 1 || courseChoice > myCourses.size()) {
                System.out.println("Μη έγκυρη επιλογή μαθήματος.");
                continue;
            }

            Courses selectedCourse = myCourses.get(courseChoice - 1);

            if (selectedCourse.getStudentList().isEmpty()) {
                System.out.println("Δεν υπάρχουν φοιτητές στη λίστα βαθμολόγησης για το μάθημα "
                        + selectedCourse.getCourseName() + ".");
            } else {
                boolean continueStudents = true;

                //Επιλογή φοιτητών
                while (continueStudents) {
                    System.out.println("\n===== ΦΟΙΤΗΤΕΣ ΠΡΟΣ ΒΑΘΜΟΛΟΓΗΣΗ ΓΙΑ ΤΟ ΜΑΘΗΜΑ "
                            + selectedCourse.getCourseName() + " =====");

                    for (int i = 0; i < selectedCourse.getStudentList().size(); i++) {
                        Student s = selectedCourse.getStudentList().get(i);
                        System.out.println((i + 1) + ". " + s.getName() + " " + s.getSurname()
                                + " - AM: " + s.getRegNum());
                    }

                    System.out.println("Επιλέξτε αριθμό φοιτητή:");
                    int studentChoice;

                    try {
                        studentChoice = Integer.parseInt(input.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Μη έγκυρη επιλογή.");
                        continue;
                    }

                    if (studentChoice < 1 || studentChoice > selectedCourse.getStudentList().size()) {
                        System.out.println("Μη έγκυρη επιλογή φοιτητή.");
                        continue;
                    }

                    Student selectedStudent = selectedCourse.getStudentList().get(studentChoice - 1);

                    int grade;
                    int examPeriod;

                    try {
                        //Εισαγωγή βαθμού
                        System.out.println("Δώστε βαθμό:");
                        grade = Integer.parseInt(input.nextLine());

                        //Εγκυρότητα βαθμού
                        while (grade < 0 || grade > 10) {
                            System.out.println("Ο βαθμός πρέπει να είναι από 0 έως 10. Ξαναδώστε βαθμό:");
                            grade = Integer.parseInt(input.nextLine());
                        }

                        //Εισαγωγή εξεταστικής
                        System.out.println("Δώστε εξεταστική περίοδο:");
                        examPeriod = Integer.parseInt(input.nextLine());

                    } catch (NumberFormatException e) {
                        System.out.println("Ο βαθμός και η εξεταστική περίοδος πρέπει να είναι αριθμοί.");
                        continue;
                    }

                    //Δημιουργία βαθμού και προσθήκη φοιτητή
                    Grades newGrade = new Grades(selectedCourse.getCourseName(), grade, examPeriod);
                    selectedStudent.addGrade(newGrade);

                    System.out.println("Ο βαθμός καταχωρίστηκε επιτυχώς για τον φοιτητή "
                            + selectedStudent.getName() + " " + selectedStudent.getSurname() + ".");

                    System.out.println("Θέλετε να συνεχίσετε με άλλον φοιτητή στο ίδιο μάθημα; Ν (ναι)/ Ο (όχι)");
                    String answerStudents = input.nextLine().toUpperCase();

                    //Συνέχεια ή όχι
                    if (answerStudents.equals("Ο")) {
                        continueStudents = false;
                    }
                }
            }

            System.out.println("Θέλετε να συνεχίσετε με άλλο μάθημα; Ν / Ο");
            String answerCourses = input.nextLine().toUpperCase();

            if (answerCourses.equals("Ο")) {
                continueCourses = false;
            }
        }
    }

    //Προβολή όλων των βαθμών των φοιτητών για τα μαθήματα του καθηγητή
    public void viewAllStudentGradesForMyCourses(List<Courses> totalCourses) {
        List<Courses> myCourses = getMyCourses(totalCourses);

        if (myCourses.isEmpty()) {
            System.out.println("Δεν υπάρχουν μαθήματα ανατεθειμένα στον καθηγητή " + getName() + ".");
            return;
        }

        //Για κάθε μάθημα
        for (Courses course : myCourses) {
            System.out.println("\n======================================");
            System.out.println("Μάθημα: " + course.getCourseName());
            System.out.println("Εξάμηνο: " + course.getSemester());
            System.out.println("======================================");

            if (course.getStudentList().isEmpty()) {
                System.out.println("Δεν υπάρχουν φοιτητές δηλωμένοι στο μάθημα αυτό.");
                continue;
            }

            boolean gradeFoundInCourse = false;

            //Για κάθε φοιτητή
            for (Student student : course.getStudentList()) {
                boolean studentHasGradeForThisCourse = false;

                //Για κάθε βαθμό του φοιτητή
                for (Grades grade : student.getGradesList()) {

                    //Αν ο βαθμός είναι για αυτό το μάθημα
                    if (grade.getCourse().equalsIgnoreCase(course.getCourseName())) {
                        if (!studentHasGradeForThisCourse) {
                            System.out.println("\nΦοιτητής: " + student.getName() + " " + student.getSurname()
                                    + " - AM: " + student.getRegNum());
                            studentHasGradeForThisCourse = true;
                        }

                        System.out.println("Βαθμός: " + grade.getGrade()
                                + " | Εξεταστική Περίοδος: " + grade.getExamPeriod());

                        gradeFoundInCourse = true;
                    }
                }

                //Αν δεν έχει βαθμό
                if (!studentHasGradeForThisCourse) {
                    System.out.println("\nΦοιτητής: " + student.getName() + " " + student.getSurname()
                            + " - AM: " + student.getRegNum());
                    System.out.println("Δεν υπάρχει ακόμη καταχωρημένη βαθμολογία για το μάθημα αυτό.");
                }
            }

            if (!gradeFoundInCourse) {
                System.out.println("\nΔεν έχουν καταχωρηθεί ακόμη βαθμολογίες για το μάθημα "
                        + course.getCourseName() + ".");
            }
        }
    }

    //Επιστρέφει τα στοιχεία του καθηγητή σε μορφή κειμένου
    @Override
    public String toString() {
        return "com.example.demo.Professor{" +
                "username='" + getUsername() + '\'' +
                ", name='" + getName() + '\'' +
                ", surname='" + getSurname() + '\'' +
                ", department='" + getDepartment() + '\'' +
                ", userID=" + getUserID() +
                ", mail='" + getMail() + '\'' +
                ", salary=" + getsalary() +
                '}';
    }
}
