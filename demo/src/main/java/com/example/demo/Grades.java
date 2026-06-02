package com.example.demo;

public class Grades {
    private String course;
    private int grade;
    private int examPeriod;

    public Grades(String course, int grade, int examPeriod) {
        this.course = course;
        this.grade = grade;
        this.examPeriod = examPeriod;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public int getExamPeriod() {
        return examPeriod;
    }

    @Override
    public String toString() {
        return "com.example.demo.Grades{" +
                "course='" + course + '\'' +
                ", grade=" + grade +
                ", examPeriod=" + examPeriod +
                '}';
    }
}
