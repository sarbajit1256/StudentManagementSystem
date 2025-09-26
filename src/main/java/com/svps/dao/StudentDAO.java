package com.svps.dao;

import com.svps.db.DBConnection;
import com.svps.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // 🔹 Add Student
    public static boolean addStudent(Student student) {
    	 String sql = "INSERT INTO studentss (Std, Roll_no, Name, AADHAAR_NO, Father_name, Mother_name, Phone, Admission_date) " +
                 "VALUES (?, ?, ?, ?, ?, ?, ?, TO_DATE(?, 'YYYY-MM-DD'))";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, student.getStd());
            ps.setInt(2, student.getRollNo());
            ps.setString(3, student.getName());
            ps.setLong(4, student.getAadhaarNo());
            ps.setString(5, student.getFatherName());
            ps.setString(6, student.getMotherName());
            ps.setString(7, student.getPhone());
            ps.setString(8, student.getAdmissionDate()); // Date as string

            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🔹 Update Student (based on original class and roll no)
    public static boolean updateStudent(Student student, String originalStd, int originalRollNo) {
        String sql = "UPDATE studentss SET Std=?, Roll_no=?, Name=?, AADHAAR_NO=?, Father_name=?, Mother_name=?, Phone=?, Admission_date=TO_DATE(?, 'YYYY-MM-DD') " +
                     "WHERE Std=? AND Roll_no=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, student.getStd());
            ps.setInt(2, student.getRollNo());
            ps.setString(3, student.getName());
            ps.setLong(4, student.getAadhaarNo());
            ps.setString(5, student.getFatherName());
            ps.setString(6, student.getMotherName());
            ps.setString(7, student.getPhone());
            ps.setString(8, student.getAdmissionDate()); // Date as string

            ps.setString(9, originalStd);
            ps.setInt(10, originalRollNo);

            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🔹 Delete Student
    public static boolean deleteStudent(String std, int rollNo) {
        String sql = "DELETE FROM studentss WHERE Std=? AND Roll_no=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, std);
            ps.setInt(2, rollNo);

            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🔹 Get All Students
    public static List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM studentss ORDER BY Std, Roll_no";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                students.add(mapRowToStudent(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return students;
    }

    // 🔹 Get Students by Class
    public static List<Student> getStudentsByClass(String std) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM studentss WHERE Std=? ORDER BY Roll_no";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, std);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                students.add(mapRowToStudent(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return students;
    }

    // 🔹 Utility method to map DB row to Student object
    private static Student mapRowToStudent(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setStd(rs.getString("Std"));
        s.setRollNo(rs.getInt("Roll_no"));
        s.setName(rs.getString("Name"));
        s.setAadhaarNo(rs.getLong("AADHAAR_NO"));
        s.setFatherName(rs.getString("Father_name"));
        s.setMotherName(rs.getString("Mother_name"));
        s.setPhone(rs.getString("Phone"));

        Date admissionDate = rs.getDate("Admission_date");
        s.setAdmissionDate(admissionDate != null ? admissionDate.toString() : "");

        return s;
    }
}







