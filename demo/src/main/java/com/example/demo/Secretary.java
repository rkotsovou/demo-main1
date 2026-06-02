package com.example.demo;

import java.util.List;
import java.util.Scanner;

public class Secretary extends User{
    private float salary;

    public Secretary() {
        super();
    }

    public Secretary(String username, String name, String surname, String department, String password, String mail, float salary){
        super(username, name, surname, department, password, mail, "SECRETARY");
        this.salary = salary;
    }

    public void setSalary(float salary) {

        this.salary = salary;
    }

    public float getSalary() {

        return salary;
    }

    //Εγγραφή φοιτητή και έλεγχος αν τα στοιχεία είναι σωστά
    public boolean registerStudent(Student std) {
        try{
            //Έλεγχος αν όλα τα πεδία είναι συμπληρωμένα
            if (std.getUsername() == null || std.getUsername().isEmpty()) return false;
            if (std.getName() == null || std.getName().isEmpty()) return false;
            if (std.getSurname() == null || std.getSurname().isEmpty()) return false;
            if (std.getDepartment() == null || std.getDepartment().isEmpty()) return false;
            if (std.getPassword() == null || std.getPassword().isEmpty()) return false;
            if (std.getMail() == null || std.getMail().isEmpty()) return false;

            return true;
        }
        catch(Exception e){
            return false;
        }
    }

    //Ολοκλήρωη εγγραφής καθηγητή βάζοντας μισθό
    public boolean registerProfessor(Professor prof) {
        Scanner input = new Scanner(System.in);

        System.out.println("Δώστε τον μισθό που αντιστοιχεί στον καθηγητή με τα παρακάτω στοιχεία: ");
        System.out.println(prof);
        System.out.println("Μισθός: ");
        try{
            float answerFloat = Float.parseFloat(input.nextLine());
            //Έλεγχος σωστού μισθού
            while(answerFloat < 0 || answerFloat > 99999){
                System.out.println("Λάθος εκχώρηση. Προσπαθήστε ξανά. ");
                answerFloat = Float.parseFloat(input.nextLine());
            }
            //Αποθήκευση μισθού
            prof.setsalary(answerFloat);
            input.close();
            return true;
        }
        catch(Exception e){
            input.close();
            return false;
        }

    }

    //Ανέβασμα βαθμών
    public void uploadGrades(){

    }

    //Ανέβασμα μαθημάτων
    public void uploadCourses(){

    }

    //Σύνδεση , έλεγχος στοιχείων και επιστροφή του γραμματέα
    public Secretary logIn(String username, String password, String department, List<Secretary> tempList){
        Secretary tempSecretary = null;

        //Αναζήτηση στη λίστα
        for (Secretary s : tempList) {
            if (s.getUsername().equals(username) && s.getPassword().equals(password) && s.getDepartment().equals(department)) {
                tempSecretary = s;
                break;
            }
        }

        //Αν βρεθεί κάνουμε σύνδεση
        if (tempSecretary != null) {
            tempSecretary.logIn();
            return tempSecretary;
        }else{
            return null;
        }

    }

    //Δημιουργία λίστας φοιτητών για βαθμολόγηση σε ένα μάθημα
    public void createGradingList(Courses course, List<Student> totalStudents){
        course.clearStudentList();

        //Προσθέτει φοιτητές που έχουν δηλώσει το μάθημα
        for (Student s : totalStudents) {
            if (s.getSelectedCourses().contains(course.getCourseName())) {
                course.addStudent(s);
            }
        }

        System.out.println("Η λίστα φοιτητών προς βαθμολόγηση για το μάθημα " +
                course.getCourseName() + " δημιουργήθηκε.");
        System.out.println("Συνολικοί φοιτητές στη λίστα: " + course.getStudentList().size());
    }

    //Επιστρέφει τα στοιχεία της γραμματείας σε μορφή κειμένου
    @Override
    public String toString() {
        return "com.example.demo.Secretary{" +
                "username='" + getUsername() + '\'' +
                ", name='" + getName() + '\'' +
                ", surname='" + getSurname() + '\'' +
                ", department='" + getDepartment() + '\'' +
                ", userID=" + getUserID() +
                ", mail='" + getMail() + '\'' +
                ", salary=" + salary +
                '}';
    }
}
