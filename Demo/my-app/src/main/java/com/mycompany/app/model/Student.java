package com.mycompany.app.model;

/**
 * Student Model Class
 * Represents a student in the system
 */
public class Student {
    private int id;
    private String name;
    private String email;
    private String phone;
    private String course;
    private double gpa;
    private String enrollmentDate;

    // Constructors
    public Student() {
    }

    public Student(String name, String email, String phone, String course, double gpa) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.course = course;
        this.gpa = gpa;
    }

    public Student(int id, String name, String email, String phone, String course, double gpa, String enrollmentDate) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.course = course;
        this.gpa = gpa;
        this.enrollmentDate = enrollmentDate;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public String getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(String enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", course='" + course + '\'' +
                ", gpa=" + gpa +
                ", enrollmentDate='" + enrollmentDate + '\'' +
                '}';
    }
}
