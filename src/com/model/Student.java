package com.model;

import java.time.LocalDate;

public class Student {
    private int studentId;
    private String name;
    private LocalDate dob;
    private int batchId;

    public Student() {}

    public Student(int studentId, String name, LocalDate dob, int batchId) {
        this.studentId = studentId;
        this.name = name;
        this.dob = dob;
        this.batchId = batchId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public int getBatchId() {
        return batchId;
    }

    public void setBatchId(int batchId) {
        this.batchId = batchId;
    }

    @Override
    public String toString() {
        return "Student [studentId=" + studentId + ", name=" + name + ", dob=" + dob + ", batchId=" + batchId + "]";
    }
}
