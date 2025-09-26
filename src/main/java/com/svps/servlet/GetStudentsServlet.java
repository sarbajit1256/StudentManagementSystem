package com.svps.servlet;

import com.svps.dao.StudentDAO;
import com.svps.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/GetStudentsServlet")
public class GetStudentsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        try {
            String stdParam = request.getParameter("std");
            StudentDAO dao = new StudentDAO();
            List<Student> students;

            if (stdParam != null && !stdParam.trim().isEmpty()) {
                students = dao.getStudentsByClass(stdParam.trim());
            } else {
                students = dao.getAllStudents();
            }

            StringBuilder json = new StringBuilder();
            json.append("[");

            for (int i = 0; i < students.size(); i++) {
                Student s = students.get(i);
                json.append("{")
                    .append("\"std\":\"").append(escape(s.getStd())).append("\",")
                    .append("\"rollNo\":").append(s.getRollNo()).append(",")
                    .append("\"name\":\"").append(escape(s.getName())).append("\",")
                    .append("\"aadhaarNo\":").append(s.getAadhaarNo()).append(",")
                    .append("\"fatherName\":\"").append(escape(s.getFatherName())).append("\",")
                    .append("\"motherName\":\"").append(escape(s.getMotherName())).append("\",")
                    .append("\"phone\":\"").append(escape(s.getPhone())).append("\",")
                    .append("\"admissionDate\":\"").append(escape(s.getAdmissionDate())).append("\"")
                    .append("}");

                if (i < students.size() - 1) {
                    json.append(",");
                }
            }

            json.append("]");
            out.print(json.toString());
        } catch (Exception e) {
            e.printStackTrace();
            out.print("[]"); // return empty array if error
        } finally {
            out.flush();
        }
    }

    // Escapes dangerous characters for safe JSON
    private String escape(String value) {
        if (value == null) return "";
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}






