package com.mycompany.app.service;

import com.mycompany.app.model.Student;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * StudentService - Business logic for student management
 * Uses in-memory storage (HashMap) for demonstration
 */
public class StudentService {
    private static final Map<Integer, Student> students = new HashMap<>();
    private static final AtomicInteger idCounter = new AtomicInteger(1000);

    static {
        // Initialize with sample data
        addSampleData();
    }

    /**
     * Add sample students for testing
     */
    private static void addSampleData() {
        students.put(1001, new Student(1001, "Raj Kumar", "raj@example.com", "9876543210", "Computer Science", 3.8, "2024-01-15"));
        students.put(1002, new Student(1002, "Priya Singh", "priya@example.com", "9876543211", "Information Technology", 3.9, "2024-01-16"));
        students.put(1003, new Student(1003, "Amit Patel", "amit@example.com", "9876543212", "Electronics", 3.5, "2024-01-17"));
        students.put(1004, new Student(1004, "Neha Sharma", "neha@example.com", "9876543213", "Mechanical", 3.7, "2024-01-18"));
        idCounter.set(1005);
    }

    /**
     * Get all students
     */
    public static List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    /**
     * Get student by ID
     */
    public static Student getStudentById(int id) {
        return students.get(id);
    }

    /**
     * Add new student
     */
    public static Student addStudent(String name, String email, String phone, String course, double gpa) {
        if (name == null || name.trim().isEmpty() || email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Name and Email are required");
        }

        Student student = new Student(idCounter.getAndIncrement(), name, email, phone, course, gpa, LocalDate.now().toString());
        students.put(student.getId(), student);
        return student;
    }

    /**
     * Update existing student
     */
    public static Student updateStudent(int id, String name, String email, String phone, String course, double gpa) {
        if (!students.containsKey(id)) {
            throw new IllegalArgumentException("Student not found with ID: " + id);
        }

        Student student = students.get(id);
        student.setName(name);
        student.setEmail(email);
        student.setPhone(phone);
        student.setCourse(course);
        student.setGpa(gpa);
        return student;
    }

    /**
     * Delete student
     */
    public static boolean deleteStudent(int id) {
        return students.remove(id) != null;
    }

    /**
     * Search students by name
     */
    public static List<Student> searchByName(String name) {
        List<Student> result = new ArrayList<>();
        String searchTerm = name.toLowerCase();
        for (Student student : students.values()) {
            if (student.getName().toLowerCase().contains(searchTerm)) {
                result.add(student);
            }
        }
        return result;
    }

    /**
     * Get students by course
     */
    public static List<Student> getStudentsByCourse(String course) {
        List<Student> result = new ArrayList<>();
        for (Student student : students.values()) {
            if (student.getCourse().equalsIgnoreCase(course)) {
                result.add(student);
            }
        }
        return result;
    }

    /**
     * Get students with GPA above threshold
     */
    public static List<Student> getStudentsByGpaThreshold(double gpa) {
        List<Student> result = new ArrayList<>();
        for (Student student : students.values()) {
            if (student.getGpa() >= gpa) {
                result.add(student);
            }
        }
        return result;
    }

    /**
     * Get total number of students
     */
    public static int getTotalStudents() {
        return students.size();
    }

    /**
     * Get average GPA
     */
    public static double getAverageGpa() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double sum = students.values().stream()
                .mapToDouble(Student::getGpa)
                .sum();
        return sum / students.size();
    }

    /**
     * Get list of all available courses
     */
    public static Set<String> getAllCourses() {
        Set<String> courses = new HashSet<>();
        for (Student student : students.values()) {
            courses.add(student.getCourse());
        }
        return courses;
    }

    /**
     * Export all students as JSON format string
     */
    public static String exportAsJson() {
        StringBuilder json = new StringBuilder("[");
        List<Student> allStudents = getAllStudents();
        for (int i = 0; i < allStudents.size(); i++) {
            Student s = allStudents.get(i);
            json.append("{")
                    .append("\"id\":").append(s.getId()).append(",")
                    .append("\"name\":\"").append(s.getName()).append("\",")
                    .append("\"email\":\"").append(s.getEmail()).append("\",")
                    .append("\"phone\":\"").append(s.getPhone()).append("\",")
                    .append("\"course\":\"").append(s.getCourse()).append("\",")
                    .append("\"gpa\":").append(s.getGpa()).append(",")
                    .append("\"enrollmentDate\":\"").append(s.getEnrollmentDate()).append("\"")
                    .append("}");
            if (i < allStudents.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");
        return json.toString();
    }
}
