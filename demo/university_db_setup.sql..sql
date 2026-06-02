-- 1. Πίνακας Χρηστών (Αντιστοιχεί στην κλάση User)
CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,            
    username VARCHAR(50) UNIQUE NOT NULL,  
    password VARCHAR(100) NOT NULL,
    name VARCHAR(50) NOT NULL,
    surname VARCHAR(50) NOT NULL,
    department VARCHAR(100) NOT NULL,
    mail VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL              
);

-- 2. Πίνακας Φοιτητών (Αντιστοιχεί στην κλάση Student)
CREATE TABLE students (
    reg_num INT PRIMARY KEY,               
    semester INT NOT NULL,
    user_id INT REFERENCES users(user_id) ON DELETE CASCADE 
);

-- 3. Πίνακας Καθηγητών (Αντιστοιχεί στην κλάση Professor)
CREATE TABLE professors (
    professor_id SERIAL PRIMARY KEY,
    salary NUMERIC(8,2) NOT NULL DEFAULT 0,
    user_id INT REFERENCES users(user_id) ON DELETE CASCADE 
);

-- 4. Πίνακας Γραμματείας (Αντιστοιχεί στην κλάση Secretary)
CREATE TABLE secretaries (
    secretary_id SERIAL PRIMARY KEY,
    salary NUMERIC(8,2) NOT NULL DEFAULT 0,
    user_id INT REFERENCES users(user_id) ON DELETE CASCADE 
);

-- 5. Πίνακας Μαθημάτων (Αντιστοιχεί στην κλάση Courses)
CREATE TABLE courses (
    course_name VARCHAR(100) PRIMARY KEY,   
    semester INT NOT NULL,
    professor_name VARCHAR(150)             
);

-- 6. Πίνακας Βαθμολογιών (Αντιστοιχεί στην κλάση Grades)
CREATE TABLE grades (
    grade_id SERIAL PRIMARY KEY,
    course_name VARCHAR(100) REFERENCES courses(course_name) ON DELETE CASCADE,
    reg_num INT REFERENCES students(reg_num) ON DELETE CASCADE,
    grade INT NOT NULL CHECK (grade >= 0 AND grade <= 10), 
    exam_period INT NOT NULL
);