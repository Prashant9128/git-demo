package com.mycompany.app.servlet;

import com.mycompany.app.model.Student;
import com.mycompany.app.service.StudentService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 * StudentServlet - Handles HTTP requests for student management
 */
@WebServlet("/api/students")
public class StudentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Access-Control-Allow-Origin", "*");

        String action = request.getParameter("action");

        try {
            if ("all".equals(action)) {
                getAllStudents(response);
            } else if ("search".equals(action)) {
                searchStudents(request, response);
            } else if ("course".equals(action)) {
                getStudentsByCourse(request, response);
            } else if ("stats".equals(action)) {
                getStatistics(response);
            } else if ("id".equals(action)) {
                getStudentById(request, response);
            } else {
                getAllStudents(response);
            }
        } catch (Exception e) {
            sendError(response, "Error: " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Access-Control-Allow-Origin", "*");

        String action = request.getParameter("action");

        try {
            if ("add".equals(action)) {
                addStudent(request, response);
            } else if ("update".equals(action)) {
                updateStudent(request, response);
            } else if ("delete".equals(action)) {
                deleteStudent(request, response);
            } else {
                sendError(response, "Unknown action");
            }
        } catch (Exception e) {
            sendError(response, "Error: " + e.getMessage());
        }
    }

    private void getAllStudents(HttpServletResponse response) throws IOException {
        PrintWriter out = response.getWriter();
        out.print(StudentService.exportAsJson());
        out.flush();
    }

    private void getStudentById(HttpServletRequest request, HttpServletResponse response) throws IOException {
        PrintWriter out = response.getWriter();
        int id = Integer.parseInt(request.getParameter("id"));
        Student student = StudentService.getStudentById(id);

        if (student != null) {
            out.print(studentToJson(student));
        } else {
            sendError(response, "Student not found");
        }
        out.flush();
    }

    private void searchStudents(HttpServletRequest request, HttpServletResponse response) throws IOException {
        PrintWriter out = response.getWriter();
        String name = request.getParameter("name");
        List<Student> results = StudentService.searchByName(name);

        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < results.size(); i++) {
            json.append(studentToJson(results.get(i)));
            if (i < results.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");
        out.print(json.toString());
        out.flush();
    }

    private void getStudentsByCourse(HttpServletRequest request, HttpServletResponse response) throws IOException {
        PrintWriter out = response.getWriter();
        String course = request.getParameter("course");
        List<Student> results = StudentService.getStudentsByCourse(course);

        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < results.size(); i++) {
            json.append(studentToJson(results.get(i)));
            if (i < results.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");
        out.print(json.toString());
        out.flush();
    }

    private void getStatistics(HttpServletResponse response) throws IOException {
        PrintWriter out = response.getWriter();
        StringBuilder json = new StringBuilder("{");
        json.append("\"totalStudents\":").append(StudentService.getTotalStudents()).append(",");
        json.append("\"averageGpa\":").append(String.format("%.2f", StudentService.getAverageGpa())).append(",");
        json.append("\"courses\":[");
        var courses = StudentService.getAllCourses();
        int i = 0;
        for (String course : courses) {
            json.append("\"").append(course).append("\"");
            if (i < courses.size() - 1) {
                json.append(",");
            }
            i++;
        }
        json.append("]}");
        out.print(json.toString());
        out.flush();
    }

    private void addStudent(HttpServletRequest request, HttpServletResponse response) throws IOException {
        PrintWriter out = response.getWriter();
        try {
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String phone = request.getParameter("phone");
            String course = request.getParameter("course");
            double gpa = Double.parseDouble(request.getParameter("gpa"));

            Student student = StudentService.addStudent(name, email, phone, course, gpa);
            out.print(studentToJson(student));
        } catch (Exception e) {
            sendError(response, "Invalid input: " + e.getMessage());
        }
        out.flush();
    }

    private void updateStudent(HttpServletRequest request, HttpServletResponse response) throws IOException {
        PrintWriter out = response.getWriter();
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String phone = request.getParameter("phone");
            String course = request.getParameter("course");
            double gpa = Double.parseDouble(request.getParameter("gpa"));

            Student student = StudentService.updateStudent(id, name, email, phone, course, gpa);
            out.print(studentToJson(student));
        } catch (Exception e) {
            sendError(response, "Invalid input: " + e.getMessage());
        }
        out.flush();
    }

    private void deleteStudent(HttpServletRequest request, HttpServletResponse response) throws IOException {
        PrintWriter out = response.getWriter();
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            boolean deleted = StudentService.deleteStudent(id);
            if (deleted) {
                out.print("{\"success\":true,\"message\":\"Student deleted successfully\"}");
            } else {
                sendError(response, "Student not found");
            }
        } catch (Exception e) {
            sendError(response, "Error: " + e.getMessage());
        }
        out.flush();
    }

    private String studentToJson(Student s) {
        return "{" +
                "\"id\":" + s.getId() + "," +
                "\"name\":\"" + s.getName() + "\"," +
                "\"email\":\"" + s.getEmail() + "\"," +
                "\"phone\":\"" + s.getPhone() + "\"," +
                "\"course\":\"" + s.getCourse() + "\"," +
                "\"gpa\":" + s.getGpa() + "," +
                "\"enrollmentDate\":\"" + s.getEnrollmentDate() + "\"" +
                "}";
    }

    private void sendError(HttpServletResponse response, String message) throws IOException {
        PrintWriter out = response.getWriter();
        out.print("{\"error\":\"" + message + "\"}");
        out.flush();
    }
}
