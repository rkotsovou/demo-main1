package com.example.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class CreateUsers {
    public static void main(String[] args) {

        //Δημιουργία test χρηστών
        User testUser = new User("testUserName", "testName", "testSurname", "testDepartment", "testPassword",  "testMail", "USER");
        Student testStudent = new Student("testStudentUserName","testStudentName", "testStudentSurname", "testStudentDepartment", "testStudentPassword", "testStudentMail", 0, "0");
        Professor testProfessor = new Professor("testProfessorUseraname", "testProfessorName", "testProfessorSurname", "testProfessorDepartment", "testProfessorPassword", "testProfessorMail",  0);
        Secretary testSecretaries = new Secretary("testSecreteryUserName", "testSecreteryName", "testSecreterySurname", "testSecreteryDepartment", "testSecreteryPassword", "testSecreteryMail", 0);

        //Λίστες αποθήκευσης όλων των χρηστών και μαθημάτων
        List<Student> totalStudents = new ArrayList<>();
        List<Professor> totalProfessors = new ArrayList<>();
        List<Secretary> totalSecretaries = new ArrayList<>();
        List<Courses> totalCourses = new ArrayList<>();

        //Λίστες προσωρινών χρηστών που περιμένουν έγκριση
        List<Student> studentsToBeRegistered= new ArrayList<>();
        List<Professor> professorsToBeRegistered= new ArrayList<>();

        //Μεταβλητές για τον έλεγχο
        Student manualStudent = null;
        String choice = "";
        Scanner input = new Scanner(System.in);
        boolean flag = true;
        int regNumCounter = 0;

        //Για την εισαγωγή στοιχείων
        String username;
        String name;
        String surname;
        String department;
        String password;
        String mail;
        int semester;
        String regNum;
        float salary;

        //Για τα logIn
        Student tempStudent = null;
        Professor tempProfessor = null;
        Secretary tempSecretary = null;

        Courses tempCourse = null;

        //Θα τρέχει μέχρι ο χρήστης να πατήσει "Έξοδος"
        while (!choice.equalsIgnoreCase("Θ")) {

            System.out.println("\n===== ΜΕΝΟΥ ΔΙΑΧΕΙΡΙΣΗΣ =====");
            System.out.println("Α. Δημιουργία Φοιτητή (Χειροκίνητα)");
            System.out.println("Β. Προβολή Φοιτητών (Από το Αρχείο)");
            System.out.println("Γ. Δημιουργία Καθηγητή (Χειροκίνητα)");
            System.out.println("Δ. Δημιουργία Μέλους Γραμματείας (Χειροκίνητα)");
            System.out.println("Ε. Είσοδος στην εφαρμογή ως φοιτητής");
            System.out.println("ΣΤ. Είσοδος στην εφαρμογή ως καθηγητής");
            System.out.println("Ζ. Είσοδος στην εφαρμογή ως μέλος της γραμματειακής υποστήριξης");
            System.out.println("Η. Τεστ εφαρμογής");
            System.out.println("Θ. Έξοδος");
            System.out.print("Επιλογή: ");
            choice = input.nextLine().toUpperCase();

            switch (choice) {
                //Δημιουργία φοιτητή
                case "Α":
                    System.out.println("Δώστε Username για νέο φοιτητή:");
                    username = input.nextLine();
                    System.out.println("Δώστε name για νέο φοιτητή:");
                    name = input.nextLine();
                    System.out.println("Δώστε surname για νέο φοιτητή:");
                    surname = input.nextLine();
                    System.out.println("Δώστε department για νέο φοιτητή:");
                    department = input.nextLine();
                    System.out.println("Δώστε password για νέο φοιτητή:");
                    password = input.nextLine();
                    System.out.println("Δώστε mail για νέο φοιτητή:");
                    mail = input.nextLine();
                    System.out.println("Δώστε semester για νέο φοιτητή(Αριθμό):");
                    semester = Integer.parseInt(input.nextLine());
                    //System.out.println("Δώστε Registration Number για νέο φοιτητή:");
                    regNumCounter++;
                    regNum = Integer.toString(regNumCounter);;
                    if (regNumCounter >=0 && regNumCounter <=9) {
                        regNum = "0000" + regNum;
                    }
                    else if(regNumCounter <=99) {
                        regNum = "000" + regNum;
                    }
                    else if(regNumCounter <=999) {
                        regNum = "00" + regNum;
                    }else if (regNumCounter<=9999) {
                        regNum = "0" + regNum;
                    }

                    //Δημιουργία αντικειμένου com.example.demo.Student
                    try {
                        manualStudent = new Student(username, name, surname, department, password, mail, semester, regNum);
                        System.out.println("Επιτυχής δημιουργία χρήστη #" + User.userCounter);

                        studentsToBeRegistered.add(manualStudent);
                        Student.saveStudentToFile(manualStudent);

                    } catch (Exception e) {
                        System.err.println("Αποτυχία δημιουργίας: " + e.getMessage());
                    }
                    break;
                //προβολή φοιτητών από το αρχείο
                case "Β":
                    System.out.println("\n--- Λίστα Φοιτητών από το Αρχείο ---");
                    List<Student> students = Student.txtHandler();
                    totalStudents.addAll(Student.txtHandler());
                    if (students != null && !students.isEmpty()) {
                        for (Student s : students) {
                            System.out.println("- " + s.getName() + " " + s.getSurname() + " (AM: " + s.getRegNum() + ")");
                        }
                        System.out.println("Συνολικό πλήθος: " + students.size());
                    } else {
                        System.out.println("Το αρχείο είναι άδειο ή δεν βρέθηκε.");
                    }
                    break;
                //Δημιουργία καθηγητή για να γίνει έγκριση
                case "Γ":
                    System.out.println("Δώστε Username για νέο καθηγητή:");
                    username = input.nextLine();
                    System.out.println("Δώστε name για νέο καθηγητή:");
                    name = input.nextLine();
                    System.out.println("Δώστε surname για νέο καθηγητή:");
                    surname = input.nextLine();
                    System.out.println("Δώστε department για νέο καθηγητή:");
                    department = input.nextLine();
                    System.out.println("Δώστε password για νέο καθηγητή:");
                    password = input.nextLine();
                    System.out.println("Δώστε mail για νέο καθηγητή:");
                    mail = input.nextLine();
                    salary = 0;

                    Professor manualProfessor = new Professor(username, name, surname ,department , password, mail, salary);
                    professorsToBeRegistered.add(manualProfessor);
                    break;
                //Δημιουργία γραμματείας
                case "Δ":
                    System.out.println("Δώστε Username για το νέο μέλος της γραμματείας:");
                    username = input.nextLine();
                    System.out.println("Δώστε name για το νέο μέλος της γραμματείας:");
                    name = input.nextLine();
                    System.out.println("Δώστε surname για το νέο μέλος της γραμματείας:");
                    surname = input.nextLine();
                    System.out.println("Δώστε department για το νέο μέλος της γραμματείας:");
                    department = input.nextLine();
                    System.out.println("Δώστε password για το νέο μέλος της γραμματείας:");
                    password = input.nextLine();
                    System.out.println("Δώστε mail για το νέο μέλος της γραμματείας");
                    mail = input.nextLine();
                    System.out.println("Δώστε salary για το νέο μέλος της γραμματείας:");
                    salary = Float.parseFloat(input.nextLine());

                    Secretary manualSecretary = new Secretary(username, name, surname , department, password, mail, salary);
                    totalSecretaries.add(manualSecretary);
                    break;
                //Σύνσεδη φοιτητή
                case "Ε":
                    flag = true;
                    tempStudent = null;
                    while( tempStudent == null && flag) {
                        System.out.println("Δώστε το username σας");
                        username = input.nextLine();
                        System.out.println("Δώστε το password σας");
                        password = input.nextLine();
                        System.out.println("Δώστε το department στο οποίο ανήκετε");
                        department = input.nextLine();

                        tempStudent = testStudent.logIn(username, password, department, totalStudents);

                        if (tempStudent == null){
                            System.out.println("Τα στοιχεία που δώσατε δεν αντιστοιχούν σε κάποιο χρήστη. Είτε τα στοιχεία που δώσατε δεν είναι σωστά, είτε η γραμματεία δεν έχει ολοκληρώσει την εγγραφή σας.");
                            System.out.println("Θέλετε να ξαναπροσπαθήσετε; \n Ν (ναι)/ Ο (όχι)");
                            String answer = input.nextLine().toUpperCase();
                            if (answer.equals("Ο")){
                                flag = false;
                            }
                        }else{
                            boolean safeFlag = true;
                            do {
                                System.out.println("\n===== ΜΕΝΟΥ ΔΙΑΧΕΙΡΙΣΗΣ ΓΙΑ ΤΟΥΣ ΜΑΘΗΤΕΣ =====");
                                System.out.println("1. Προβολή Βαθμών");
                                System.out.println("2. Προβολή Στοιχείων φοιτητή");
                                System.out.println("3. Έξοδος");
                                System.out.print("Επιλογή: ");

                                int choice2 = Integer.parseInt(input.nextLine());

                                if (choice2 == 1) {
                                    tempStudent.viewGrades();
                                }else if(choice2 == 2){
                                    System.out.println(tempStudent.toString());
                                }else if(choice2 == 3){
                                    safeFlag = false;
                                }else{
                                    System.out.println("Παρακαλώ δώστε τον σωστό αριθμό (1, 2, ή 3)");
                                }
                            }while(safeFlag);

                        }
                    }
                    break;
                //Σύνδεση καθηγητή
                case "ΣΤ":
                    flag = true;
                    tempProfessor = null;
                    while( tempProfessor == null && flag) {
                        System.out.println("Δώστε το username σας");
                        username = input.nextLine();
                        System.out.println("Δώστε το password σας");
                        password = input.nextLine();
                        System.out.println("Δώστε το department στο οποίο ανήκετε");
                        department = input.nextLine();

                        tempProfessor = testProfessor.logIn(username, password, department, totalProfessors);

                        if (tempProfessor == null){
                            System.out.println("Τα στοιχεία που δώσατε δεν αντιστοιχούν σε κάποιο χρήστη. Είτε τα στοιχεία που δώσατε δεν είναι σωστά, είτε η γραμματεία δεν έχει ολοκληρώσει την εγγραφή σας.");
                            System.out.println("Θέλετε να ξαναπροσπαθήσετε; \n Ν (ναι)/ Ο (όχι)");
                            String answer = input.nextLine().toUpperCase();
                            if (answer.equals("Ο")){
                                flag = false;
                            }
                        }else{
                            boolean safeFlag = true;
                            do {
                                System.out.println("\n===== ΜΕΝΟΥ ΔΙΑΧΕΙΡΙΣΗΣ ΓΙΑ ΤΟΥΣ ΚΑΘΗΓΗΤΕΣ =====");
                                System.out.println("1. Υποβολή βαθμών");
                                System.out.println("2. Προβολή βαθμών φοιτητών");
                                System.out.println("3. Προβολή βαθμών φοιτητών");
                                System.out.println("4. Έξοδος");
                                System.out.print("Επιλογή: ");

                                int choice2 = Integer.parseInt(input.nextLine());

                                if (choice2 == 1) {
                                    tempProfessor.setGradeToStudent(totalCourses);
                                }else if(choice2 == 2){
                                    tempProfessor.viewAllStudentGradesForMyCourses(totalCourses);
                                }else if(choice2 == 3){
                                    System.out.println(tempProfessor.toString());
                                }else if(choice2 == 4){
                                    safeFlag = false;
                                }else{
                                    System.out.println("Παρακαλώ δώστε τον σωστό αριθμό (1, 2, ή 3)");
                                }
                            }while(safeFlag);
                        }
                    }
                    break;
                //Σύνδεση γραμματείας
                case "Ζ":
                    flag = true;
                    tempSecretary = null;
                    while( tempSecretary == null && flag) {
                        System.out.println("Δώστε το username σας");
                        username = input.nextLine();
                        System.out.println("Δώστε το password σας");
                        password = input.nextLine();
                        System.out.println("Δώστε το department στο οποίο ανοίκεται");
                        department = input.nextLine();

                        tempSecretary = testSecretaries.logIn(username, password, department, totalSecretaries);

                        if (tempSecretary == null) {
                            System.out.println("Τα στοιχεία που δώσατε δεν αντιστοιχούν σε κάποιο χρήστη. Είτε τα στοιχεία που δώσατε δεν είναι σωστά.");
                            System.out.println("Θέλετε να ξαναπροσπαθήσετε; \n Ν (ναι)/ Ο (όχι)");
                            String answer = input.nextLine().toUpperCase();
                            if (answer.equals("Ο")) {
                                flag = false;
                            }
                        }

                        if (tempSecretary != null) {
                            boolean safeFlag = true;
                            do {
                                System.out.println("\n===== ΜΕΝΟΥ ΔΙΑΧΕΙΡΙΣΗΣ ΓΙΑ ΤΙΣ ΓΡΑΜΜΑΤΕΙΣ =====");
                                System.out.println("1. Ολοκλήρωση εγγραφής φοιτητών.");
                                System.out.println("2. Ολοκλήρωση εγγραφής καθηγητών.");
                                System.out.println("3. Δημιουργία εγγραφής μαθήματος.");
                                System.out.println("4. Ανάθεση καθηγητή σε μάθημα.");
                                System.out.println("5. Δημιουργία λίστας φοιτητών προς βαθμολόγηση.");
                                System.out.println("6. Έξοδος");
                                System.out.print("Επιλογή: ");

                                int choice2 = Integer.parseInt(input.nextLine());

                                if (choice2 == 1) {
                                    if (!studentsToBeRegistered.isEmpty()) {
                                        System.out.println("Υπάρχουν μαθητές για τους οποίους εκκρεμεί η ολοκλήρωση της εγγραφής τους στην πλατφόρμα.\n" +
                                                "Θέλετε να ξεκινήσει η διαδικασία;\n" +
                                                "N (ναι)/ Ο (όχι) ");
                                        String answer = input.nextLine().toUpperCase();

                                        if (answer.equals("N")) {
                                            List<Student> studentsToRemove = new ArrayList<>();

                                            for (Student s : studentsToBeRegistered) {
                                                boolean complete = tempSecretary.registerStudent(s);
                                                if (complete) {
                                                    totalStudents.add(s);
                                                    Student.saveStudentToFile(s);
                                                    studentsToRemove.add(s);
                                                } else {
                                                    System.out.println(s.toString());
                                                    System.out.println("Αυτός ο φοιτητής είναι πιθανό να μην έχει έγκυρα στοιχεία μιας και η οριστικοποίηση \n" +
                                                            "της εγγραφής του απέτυχε.");
                                                }
                                            }

                                            studentsToBeRegistered.removeAll(studentsToRemove);
                                        }
                                    } else {
                                        System.out.println("Δεν υπάρχουν φοιτητές που αναμένουν την ολοκλήρωση της εγγραφής τους.");
                                    }
                                } else if (choice2 == 2) {

                                    if (!professorsToBeRegistered.isEmpty()) {
                                        System.out.println("Υπάρχουν καθηγητές για τους οποίους εκκρεμεί η ολοκλήρωση της εγγραφής τους στην πλατφόρμα.\n" +
                                                "Θέλετε να ξεκινήσει η διαδικασία;\n" +
                                                "N (ναι)/ Ο (όχι) ");
                                        String answer = input.nextLine().toUpperCase();

                                        if (answer.equals("N")) {
                                            List<Professor> professorsToRemove = new ArrayList<>();

                                            for (Professor p : professorsToBeRegistered) {
                                                boolean complete = tempSecretary.registerProfessor(p);

                                                if (complete) {
                                                    totalProfessors.add(p);
                                                    professorsToRemove.add(p);
                                                } else {
                                                    System.out.println(p.toString());
                                                    System.out.println("Αυτός ο καθηγητής είναι πιθανό να μην έχει έγκυρα στοιχεία μιας και η οριστικοποίηση \n" +
                                                            "της εγγραφής του απέτυχε.");
                                                }
                                            }

                                            professorsToBeRegistered.removeAll(professorsToRemove);
                                        }
                                    } else {
                                        System.out.println("Δεν υπάρχουν καθηγητές που αναμένουν ολοκλήρωση εγγραφής.");
                                    }
                                } else if (choice2 == 3) {
                                    System.out.println("Δώστε το όνομα του μαθήματος: ");
                                    String courseName = input.nextLine().toUpperCase(); //!!! ΠΟΛΥ ΣΗΜΑΝΤΙΚΟ ΟΤΙ ΕΙΝΑΙΣΤΑ ΚΕΦΑΛΑΙΑ !!!
                                    System.out.println("Δώστε το εξάμηνο στο οποίο το μάθημα διδάσκεται (αριθμό):");
                                    boolean intFlag = true;
                                    int courseSemester = 0;

                                    while (intFlag) {
                                        try {
                                            courseSemester = Integer.parseInt(input.nextLine());
                                            intFlag = false;
                                        } catch (NumberFormatException e) {
                                            System.out.println("Το εξάμηνο που δώσατε δεν είναι σωστός αριθμός. \n Παρακαλώ ξαναπροσπαθήστε. ");
                                        }
                                    }
                                    System.out.println("Δώστε το όνομα του υπεύθυνου καθηγητή για το μάθημα αυτό (ένα μόνο)."); //!!! ΠΟΛΥ ΣΗΜΑΝΤΙΚΟ ΟΤΙ ΕΙΝΑΙΣΤΑ ΚΕΦΑΛΑΙΑ !!!
                                    String professorName = input.nextLine().toUpperCase();


                                    tempCourse = new Courses(courseName, courseSemester, professorName);
                                    totalCourses.add(tempCourse);

                                } else if (choice2 == 4) {
                                    if (!totalCourses.isEmpty()) {
                                        for (Courses c : totalCourses) {
                                            System.out.println(c.toString() + "\n");
                                        }

                                        boolean flag4 = false;
                                        do {
                                            System.out.print("Δώστε το όνομα του μαθήματος που θέλετε να επεξεργαστείτε: ");
                                            String cour = input.nextLine().toUpperCase();

                                            tempCourse = null;
                                            for (Courses c : totalCourses) {
                                                if (c.getCourseName().toUpperCase().equals(cour)) {
                                                    tempCourse = c;
                                                    break;
                                                }
                                            }

                                            if (tempCourse == null) {
                                                System.out.println("Δεν βρέθηκε το όνομα του μαθήματος");
                                            } else {
                                                tempCourse.setProfessorList(totalProfessors);
                                            }

                                            System.out.println("Θέλετε να συνεχίσετε; Ν (ναι)/ Ο (όχι)");
                                            String answer = input.nextLine().toUpperCase();
                                            if (answer.equals("Ο")) {
                                                flag4 = true;
                                            }

                                        } while (!flag4);
                                    } else {
                                        System.out.println("Δεν υπάρχουν μαθήματα...");
                                    }
                                } else if (choice2 == 5) {
                                    if (!totalCourses.isEmpty()) {
                                        for (Courses c : totalCourses) {
                                            System.out.println(c.toString() + "\n");
                                        }
                                        System.out.println("Δώστε το όνομα του μαθήματος για το οποίο θέλετε να δημιουργηθεί λίστα βαθμολόγησης:");
                                        String cour = input.nextLine().toUpperCase();

                                        tempCourse = null;
                                        for (Courses c : totalCourses) {
                                            if (c.getCourseName().toUpperCase().equals(cour)) {
                                                tempCourse = c;
                                                break;
                                            }
                                        }

                                        if (tempCourse != null) {
                                            tempSecretary.createGradingList(tempCourse, totalStudents);
                                            System.out.println("Οι φοιτητές στη λίστα είναι:");
                                            for (Student s : tempCourse.getStudentList()) {
                                                System.out.println(s.getName() + " " + s.getSurname() + " - AM: " + s.getRegNum());
                                            }
                                        } else {
                                            System.out.println("Δεν βρέθηκε το μάθημα.");
                                        }
                                    } else {
                                        System.out.println("Δεν υπάρχουν μαθήματα.");
                                    }

                                } else if (choice2 == 6) {
                                    safeFlag = false;
                                }
                                System.out.println("Θέλετε να συνεχίσετε; \n Ν (ναι)/ Ο (όχι)");
                                String answer = input.nextLine().toUpperCase();
                                if (answer.equals("Ο")) {
                                    safeFlag = false;
                                }else{
                                    System.out.println("Παρακαλώ δώστε τον σωστό αριθμό (1, 2, 3, 4, 5 ή 6.)");
                                }
                            }while(safeFlag);
                        }
                    }
                    break;
                //Test δημιουργίας φοιτητή
                case "Η":
                    System.out.print("Δώστε το username της επιλογής σας:");
                     String username1 = input.nextLine();

                    System.out.print("Δώστε το όνομά σας:");
                    String name1 = input.nextLine();

                    System.out.print("Δώστε το επίθετό σας:");
                    String surname1 = input.nextLine();

                    System.out.print("Δώστε το τμήμα σας:");
                    String department1 = input.nextLine();

                    System.out.print("Δώστε έναν κωδικό:");
                    String password1 = input.nextLine();

                    System.out.print("Δώστε ένα ενδεικτικό userID:");
                    int userID1 = input.nextInt();
                    input.nextLine();

                    System.out.print("Δώστε το mail:");
                    String mail1 = input.nextLine();

                    System.out.print("Δώστε το εξάμηνο στο οποίο βρίσκεστε:");
                    int semester1 = input.nextInt();
                    input.nextLine();

                    System.out.print("Δώστε ένα ενδεικτικό registration number:");
                    String regNum1 = input.nextLine();

                    Student testStudent1 = new Student(username1, name1, surname1, department1, password1, mail1, semester1, regNum1);
                    System.out.println(testStudent1);
                    break;
                //Αποσύνδεση όλων και έξοδος
                case "Θ":
                    if (tempStudent != null) tempStudent.logOut();
                    if (tempSecretary != null) tempSecretary.logOut();
                    if (tempProfessor != null) tempProfessor.logOut();
                    System.out.println("Έξοδος από την εφαρμογή. Αντίο!");
                    break;

                default:
                    System.out.println("Μη έγκυρη επιλογή. Δοκιμάστε ξανά (Α, Β, Γ, Δ, Ε, ΣΤ, Ζ, Η ή Θ).");
            }
        }
        //Κλείσιμο Scanner
        input.close();
    }
}