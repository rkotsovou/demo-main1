-- Καθαρισμός προηγούμενων δοκιμαστικών δεδομένων (για να μην υπάρχουν διπλογραφές)
TRUNCATE TABLE grades, courses, students, professors, secretaries, users RESTART IDENTITY CASCADE;

-- 1. ΕΙΣΑΓΩΓΗ ΧΡΗΣΤΩΝ (Πίνακας users)
-- id = 1: Γραμματεία
INSERT INTO users (username, password, name, surname, department, mail, role)
VALUES ('secret1', '1234', 'Ελένη', 'Γεωργίου', 'Πληροφορικής', 'eleni@unipi.gr', 'SECRETARY');

-- id = 2: Καθηγητής
INSERT INTO users (username, password, name, surname, department, mail, role)
VALUES ('prof1', '1234', 'Δημήτρης', 'Αποστόλου', 'Πληροφορικής', 'apostolou@unipi.gr', 'PROFESSOR');

-- id = 3: Φοιτητής 1
INSERT INTO users (username, password, name, surname, department, mail, role)
VALUES ('stud1', '1234', 'Γιώργος', 'Νικολάου', 'Πληροφορικής', 'student1@unipi.gr', 'STUDENT');

-- id = 4: Φοιτητής 2
INSERT INTO users (username, password, name, surname, department, mail, role)
VALUES ('stud2', '1234', 'Μαρία', 'Παπαδοπούλου', 'Πληροφορικής', 'student2@unipi.gr', 'STUDENT');


-- 2. ΕΙΣΑΓΩΓΗ ΣΤΟΥΣ ΥΠΟΛΟΙΠΟΥΣ ΠΙΝΑΚΕΣ (Με βάση τα user_id)
-- Γραμματεία (Συνδέεται με user_id = 1)
INSERT INTO secretaries (salary, user_id) VALUES (1500.00, 1);

-- Καθηγητές (Συνδέεται με user_id = 2)
INSERT INTO professors (salary, user_id) VALUES (2000.00, 2);

-- Φοιτητές (Συνδέονται με user_id = 3 και 4)
INSERT INTO students (reg_num, semester, user_id) VALUES (22001, 4, 3);
INSERT INTO students (reg_num, semester, user_id) VALUES (22002, 4, 4);


-- 3. ΕΙΣΑΓΩΓΗ ΜΑΘΗΜΑΤΩΝ (Πίνακας courses)
INSERT INTO courses (course_name, semester, professor_name) 
VALUES ('Αντικειμενοστρεφής Προγραμματισμός', 4, 'Δημήτρης Αποστόλου');

INSERT INTO courses (course_name, semester, professor_name) 
VALUES ('Βάσεις Δεδομένων', 4, 'Δημήτρης Αποστόλου');


-- 4. ΕΙΣΑΓΩΓΗ ΒΑΘΜΟΛΟΓΙΩΝ (Πίνακας grades)
-- Ο Φοιτητής 22001 παίρνει 8 στα Αντικειμενοστρεφή
INSERT INTO grades (course_name, reg_num, grade, exam_period) 
VALUES ('Αντικειμενοστρεφής Προγραμματισμός', 22001, 8, 1);

-- Ο Φοιτητής 22002 παίρνει 9 στις Βάσεις Δεδομένων
INSERT INTO grades (course_name, reg_num, grade, exam_period) 
VALUES ('Βάσεις Δεδομένων', 22002, 9, 1);