package com.example.demo;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class Courses {
    private String courseName;
    private int semester;
    private String professorName;
    private List<Professor> professorList = new ArrayList<>();
    private List<Student> studentList = new ArrayList<>();

    //Constructor
    public Courses(String courseName, int semester, String professorName ) {
        this.courseName = courseName;
        this.semester = semester;
        this.professorName = professorName;
    }

    public void setCourseName(String courseName) {

        this.courseName = courseName;
    }
    public String getCourseName() {

        return courseName;
    }

    public void setSemester(int semester) {

        this.semester = semester;
    }

    public int getSemester() {

        return semester;
    }

    public void setProfessorName(String professorName) {

        this.professorName = professorName;
    }

    public String getProfessorName() {

        return professorName;
    }

    public void setStudentList(List<Student> studentList) {
        this.studentList = studentList;
    }

    public List<Student> getStudentList() {
        return studentList;
    }

    public List<Professor> getProfessorList() {
        return professorList;
    }

    public void setProfessorList(List<Professor> professorList) {
        boolean flag = false;
        Scanner s = new Scanner(System.in);
        do{
            System.out.println("Δώστε το όνομα του καθηγητή: ");
            String professorName = s.nextLine().toUpperCase();
            System.out.println("Δώστε το επίθετο του καθηγητή");
            String professorSurname = s.nextLine().toUpperCase();
            System.out.println("Δώστε το τμήμα στο οποίο ανήκει ο καθηγητής");
            String professorDepartment = s.nextLine().toUpperCase();

            //Αναζήτηση του καθηγητή στη λίστα
            boolean found = false;
            for (Professor professor : professorList){
                if( professor.getName().toUpperCase().equals(professorName) && professor.getSurname().toUpperCase().equals(professorSurname) && professor.getDepartment().toUpperCase().equals(professorDepartment) ) {

                    //Αν βρεθεί προστίθεται στη λίστα καθηγητών
                    this.professorList.add(professor);

                    //Ενημερώνεται και το όνομα καθηγητή
                    this.professorName = professor.getName() + " " + professor.getSurname();
                    System.out.println("Ο καθηγητής βρέθηκε και τοποθετήθηκε στη λίστα καθηγητών του μαθήματος: " + this.courseName);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Ο καθηγητής δεν βρέθηκε...");
            }
            System.out.println("Θέλετε να συνεχίσετε; Ν (ναι)/ Ο (όχι)");
            String answer = s.nextLine().toUpperCase();
            if(answer.equals("Ο")){
                flag = true;
            }
        }while(!flag);
    }

    //Προσθέτει έναν φοιτητή στη λίστα φοιτητών
    public void addStudent(Student student) {
        studentList.add(student);
    }

    //Διαγράφει όλους τους φοιτητές από τη λίστα
    public void clearStudentList() {
        studentList.clear();
    }

    //Μετατρέπει το αντικείμενο σε κείμενο
    @Override
    public String toString() {
        return "com.example.demo.Courses{" +
                "courseName='" + courseName + '\'' +
                ", semester=" + semester +
                ", professorName='" + professorName + '\'' +
                '}';
    }
}
