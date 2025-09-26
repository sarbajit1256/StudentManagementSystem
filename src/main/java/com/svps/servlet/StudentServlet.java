package com.svps.servlet;

import com.svps.dao.StudentDAO;
import com.svps.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        StudentDAO dao = new StudentDAO();

        String std = request.getParameter("std");
        String rollStr = request.getParameter("roll_no");
        String name = request.getParameter("name");
        String aadhaarStr = request.getParameter("aadhaar_no");
        String fatherName = request.getParameter("father_name");
        String motherName = request.getParameter("mother_name");
        String phone = request.getParameter("phone");
        String admissionDate = request.getParameter("admission_date");

        int rollNo = 0;
        long aadhaarNo = 0;

        try {
            rollNo = Integer.parseInt(rollStr);
            aadhaarNo = Long.parseLong(aadhaarStr);
        } catch (NumberFormatException ignored) {}

        String message = "";

        switch (action) {
            case "add" -> {
                if (std != null && !std.isEmpty() && rollNo > 0) {
                    Student student = new Student(std, rollNo, name, aadhaarNo, fatherName, motherName, phone, admissionDate);
                    boolean added = dao.addStudent(student);
                    message = added ? "Student added successfully." : "Failed to add student.";
                } else {
                    message = "Class and Roll No are required.";
                }
            }

            case "update" -> {
                String originalStd = request.getParameter("original_std");
                String originalRollStr = request.getParameter("original_roll_no");
                int originalRollNo = 0;

                try {
                    originalRollNo = Integer.parseInt(originalRollStr);
                } catch (NumberFormatException ignored) {}

                if (originalStd != null && !originalStd.isEmpty() && originalRollNo > 0) {
                    Student student = new Student(std, rollNo, name, aadhaarNo, fatherName, motherName, phone, admissionDate);
                    boolean updated = dao.updateStudent(student, originalStd, originalRollNo);
                    message = updated ? "Student updated successfully." : "Failed to update student.";
                } else {
                    message = "Original Class and Roll No are required.";
                }
            }

            case "delete" -> {
                String delStd = request.getParameter("delete_std");
                String delRollStr = request.getParameter("delete_roll_no");
                try {
                    int delRoll = Integer.parseInt(delRollStr);
                    boolean deleted = dao.deleteStudent(delStd, delRoll);
                    message = deleted ? "Deleted successfully." : "Failed to delete student.";
                } catch (NumberFormatException e) {
                    message = "Invalid Roll No for deletion.";
                }
            }

            default -> message = "Invalid action.";
        }

        request.setAttribute("message", message);
        request.getRequestDispatcher("success.html").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String std = request.getParameter("std");
        StudentDAO dao = new StudentDAO();

        List<Student> students;
        if (std != null && !std.trim().isEmpty()) {
            students = dao.getStudentsByClass(std.trim());
        } else {
            students = dao.getAllStudents();
        }

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Students</title></head><body>");
        out.println("<h2>Students in " + (std != null ? std : "All Classes") + "</h2>");
        out.println("<table border='1'><tr>" +
                "<th>Class</th><th>Roll No</th><th>Name</th>" +
                "<th>Aadhaar No</th><th>Father</th><th>Mother</th>" +
                "<th>Phone</th><th>Admission Date</th></tr>");

        for (Student s : students) {
            out.println("<tr>" +
                    "<td>" + s.getStd() + "</td>" +
                    "<td>" + s.getRollNo() + "</td>" +
                    "<td>" + s.getName() + "</td>" +
                    "<td>" + s.getAadhaarNo() + "</td>" +
                    "<td>" + s.getFatherName() + "</td>" +
                    "<td>" + s.getMotherName() + "</td>" +
                    "<td>" + s.getPhone() + "</td>" +
                    "<td>" + s.getAdmissionDate() + "</td>" +
                    "</tr>");
        }

        out.println("</table><br><a href='classwise.html'>Back</a>");
        out.println("</body></html>");
    }
}





