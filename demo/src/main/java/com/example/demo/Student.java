package com.example.demo;

import java.io.File;               // Για το αντικείμενο του αρχείου
import java.io.FileNotFoundException; // Για τη διαχείριση του σφάλματος αν δεν βρεθεί το αρχείο
import java.util.Scanner;          // Για να διαβάσεις το περιεχόμενο του αρχείου
import java.util.List;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
public class Student extends User{
    private int semester;
    private final int regNum;
    //private int passedCources;
    private List<String> selectedCourses = new ArrayList<>();
    private List<Grades> gradesList = new ArrayList<>();


    public Student(){
        super();
        this.regNum = 0;
    }

    public Student(String username, String name, String surname, String department, String password, String mail, int semester, String regNum)
    {
        super(username, name, surname, department, password, mail, "STUDENT");
        this.semester = semester;
        //Μετστροπή του regNum σε ακέραιο
        try{
            this.regNum = Integer.parseInt(regNum);
        }catch(NumberFormatException e){
            throw new InvalidRegNumException("Μη έγκυρος Αριθμός Μητρώου. Πρέπει να είναι ακέραιος.");
        }

    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int s) {
        semester = s;
    }

    public int getRegNum() {
        return regNum;
    }

    public List<String> getSelectedCourses() {
        return selectedCourses;
    }

    public void setSelectedCourses(List<String> sc) {
        selectedCourses = sc;
    }

    //Προσθέτει ένα μάθημα στη λίστα
    public void addSelectedCourse(String courseName) {
        selectedCourses.add(courseName);
    }

    public List<Grades> getGradesList() {
        return gradesList;
    }

    public void setGradesList(List<Grades> gradesList) {
        this.gradesList = gradesList;
    }

    //Προσθέτει έναν βαθμό στη λίστα
    public void addGrade(Grades grade) {
        gradesList.add(grade);
    }

    //Εμφανίζει όλους τους βαθμούς του φοιτητή
    public void viewGrades() {
        if (gradesList.isEmpty()) {
            System.out.println("Δεν υπάρχουν καταχωρημένες βαθμολογίες για τον φοιτητή " + getName() + ".");
        } else {
            System.out.println("Βαθμολογίες για τον φοιτητή " + getName() + " " + getSurname() + ":");
            for (Grades g : gradesList) {
                System.out.println(g);
            }
        }
    }

    //Διαβάζει φοιτητές από το αρχείο students.txt
    public static List<Student> txtHandler() {
        List<Student> loadedStudents = new ArrayList<>();

        try {
            File file = new File("students.txt");
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                try {
                    String line = scanner.nextLine();

                    if (line.trim().isEmpty()) continue; // Αγνοεί κενές γραμμές

                    String[] parts = line.split(",");

                    //Έλεγχος σωστών δεδομένων
                    if (parts.length < 8) {
                        throw new Exception("Ελλιπή στοιχεία στη γραμμή: " + line);
                    }

                    //ανΑγνωση στοιχείων
                    String username = parts[0].trim();
                    String name = parts[1].trim();
                    String surname = parts[2].trim();
                    String department = parts[3].trim();
                    String password = parts[4].trim();
                    String mail = parts[5].trim();
                    int semester = Integer.parseInt(parts[6].trim());
                    String regNum = parts[7].trim();

                    //Δημιουργία φοιτητή
                    Student tempStudent = new Student(username, name, surname, department, password, mail, semester, regNum);

                    loadedStudents.add(tempStudent);
                    System.out.println("Επιτυχής εισαγωγή: " + tempStudent.getName());

                } catch (InvalidRegNumException e) {
                    System.err.println("Σφάλμα Αριθμού Μητρώου: " + e.getMessage());
                } catch (NumberFormatException e) {
                    System.err.println("Σφάλμα: Το semester πρέπει να είναι αριθμός.");
                } catch (Exception e) {
                    System.err.println("Σφάλμα στην επεξεργασία γραμμής: " + e.getMessage());
                }
            }

            scanner.close();

        } catch (FileNotFoundException e) {
            System.err.println("Το αρχείο 'students.txt' δεν βρέθηκε.");
        }
        return loadedStudents;
    }

    //Αποθηκεύει έναν φοιτητή στο αρχείο
    public static void saveStudentToFile(Student s) {
        try (FileWriter fw = new FileWriter("students.txt", true); // Το 'true' σημαίνει Append
             PrintWriter out = new PrintWriter(fw)) {

            //Δημιουργία γραμμής δεδομένων
            String line = s.getUsername() + "," +
                    s.getName() + "," +
                    s.getSurname() + "," +
                    s.getDepartment() + "," +
                    s.getPassword() + "," +
                    s.getMail() + "," +
                    s.getSemester() + "," +
                    s.getRegNum();

            out.println(line);
            System.out.println("Ο φοιτητής αποθηκεύτηκε μόνιμα στο αρχείο!");

        } catch (IOException e) {
            System.err.println("Σφάλμα κατά την εγγραφή στο αρχείο: " + e.getMessage());
        }
    }

    //Σύνδεση, έλεγχος στοιχείων και επιστροφή φοιτητών
    public Student logIn(String username, String password, String department, List<Student> tempList){
        Student tempStudent = null;
        //Αναζήτηση στη λίστα
        for (Student s : tempList) {
            if (s.getUsername().equals(username) && s.getPassword().equals(password) && s.getDepartment().equals(department)) {
                tempStudent = s;
                break;
            }
        }
        if (tempStudent != null) {
            tempStudent.logIn();
            return tempStudent;
        }else{
            return null;
        }

    }

    //Εμφανίζει τα στοιχεία του φοιτητή
    @Override
    public String toString() {
        return "com.example.demo.Student{" +
                "username='" + getUsername() + '\'' +
                ", name='" + getName() + '\'' +
                ", surname='" + getSurname() + '\'' +
                ", department='" + getDepartment() + '\'' +
                ", userID=" + getUserID() +
                ", mail='" + getMail() + '\'' +
                ", semester=" + semester +
                ", regNum=" + regNum +
                '}';
    }


}
