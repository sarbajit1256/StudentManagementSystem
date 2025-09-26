package com.svps.model;

public class Student {
    private String std;             // Current class
    private int rollNo;             // Current roll no
    private String name;
    private long aadhaarNo;
    private String fatherName;
    private String motherName;
    private String phone;
    private String admissionDate;

    // 🔹 Additional fields to track original identity for updates
    private String originalStd;
    private int originalRollNo;

    // 🔹 No-arg constructor
    public Student() {}

    // 🔹 All-args constructor
    public Student(String std, int rollNo, String name, long aadhaarNo, String fatherName,
                   String motherName, String phone, String admissionDate) {
        this.std = std;
        this.rollNo = rollNo;
        this.name = name;
        this.aadhaarNo = aadhaarNo;
        this.fatherName = fatherName;
        this.motherName = motherName;
        this.phone = phone;
        this.admissionDate = admissionDate;
    }

    // 🔹 Full constructor with original values (optional)
    public Student(String std, int rollNo, String name, long aadhaarNo, String fatherName,
                   String motherName, String phone, String admissionDate,
                   String originalStd, int originalRollNo) {
        this(std, rollNo, name, aadhaarNo, fatherName, motherName, phone, admissionDate);
        this.originalStd = originalStd;
        this.originalRollNo = originalRollNo;
    }

    // ✅ Getters
    public String getStd() {
        return std;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public long getAadhaarNo() {
        return aadhaarNo;
    }

    public String getFatherName() {
        return fatherName;
    }

    public String getMotherName() {
        return motherName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public String getOriginalStd() {
        return originalStd;
    }

    public int getOriginalRollNo() {
        return originalRollNo;
    }

    // ✅ Setters
    public void setStd(String std) {
        this.std = std;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAadhaarNo(long aadhaarNo) {
        this.aadhaarNo = aadhaarNo;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAdmissionDate(String admissionDate) {
        this.admissionDate = admissionDate;
    }

    public void setOriginalStd(String originalStd) {
        this.originalStd = originalStd;
    }

    public void setOriginalRollNo(int originalRollNo) {
        this.originalRollNo = originalRollNo;
    }

    // ✅ toString
    @Override
    public String toString() {
        return "Student{" +
               "Class='" + std + '\'' +
               ", RollNo=" + rollNo +
               ", Name='" + name + '\'' +
               ", AadhaarNo=" + aadhaarNo +
               ", Father='" + fatherName + '\'' +
               ", Mother='" + motherName + '\'' +
               ", Phone='" + phone + '\'' +
               ", AdmissionDate='" + admissionDate + '\'' +
               ", OriginalClass='" + originalStd + '\'' +
               ", OriginalRollNo=" + originalRollNo +
               '}';
    }
}




