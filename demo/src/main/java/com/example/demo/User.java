package com.example.demo;

public class User {
    private String username;
    private String name;
    private String surname;
    private String department;
    private String password;
    private int userID;
    private String mail;
    //public static int userCounter = 0;
    private String role;
    private boolean logedIn;
    public static int userCounter = 0;

    public User(){

    };

    // Constructor για δημιουργία νέου χρήστη (πριν μπει στη βάση)
    public User(String username, String name, String surname, String department, String password, String mail, String role) {
        this.username = username;
        this.name = name;
        this.surname = surname;
        this.department = department;
        this.password = password;
        this.mail = mail;
        this.role = role;
        this.logedIn = false;
        userCounter++;
    }

    // ΝΕΟΣ CONSTRUCTOR: Τον χρησιμοποιούμε όταν διαβάζουμε τον χρήστη ΑΠΟ τη βάση δεδομένων
    public User(int userID, String username, String name, String surname, String department, String password, String mail, String role) {
        this.userID = userID;
        this.username = username;
        this.name = name;
        this.surname = surname;
        this.department = department;
        this.password = password;
        this.mail = mail;
        this.role = role;
        this.logedIn = false;
        userCounter++;
    }

    public String getUsername() {

        return username;
    }

    public void setUsername(String un) {

        username = un;
    }

    public String getName() {

        return name;
    }

    public void setName(String n) {

        name = n;
    }

    public String getSurname() {

        return surname;
    }

    public void setSurname(String sn) {

        surname = sn;
    }

    public String getDepartment() {

        return department;
    }

    public void setDepartment(String d) {

        department = d;
    }

    public String getPassword() {

        return password;
    }

    public void setPassword(String p) {

        password = p;
    }

    public int getUserID() {

        return userID;
    }

    //Προφανός δεν χρειάζεται setter για τo userID

    public String getMail() {

        return mail;
    }

    public void setMail(String m) {

        mail = m;
    }

   /* public int getUserCounter() {

        return userCounter;
    }*/

    public boolean getLogedIn() {

        return logedIn;
    }

    public void setLogedIn(boolean l) {

        logedIn = l;
    }

    //Σύνδεση χρήστη
    public void logIn() {
        logedIn = true;
    }

    //Αποσύνδεση χρήστη και εμφάνιση μηνύματος
    public void logOut() {
        logedIn = false;
        System.out.println("Ο χρήστης " + username + " έκανε έξοδο.");
    }

    //Κάνουμε override  την toString για να εμφανίζονται πιο όμορφα τα δεδομένα του κάθε μαθητή/ φοιτιτή
    @Override
    public String toString() {
        return "com.example.demo.User{" +
                "username='" + username + '\'' +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", department='" + department + '\'' +
                ", userID=" + userID +
                ", mail='" + mail + '\'' +
                ", role='" + role + '\'' +
                '}';
    }

}

