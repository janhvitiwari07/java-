package com.model;

import java.time.LocalDate;

public class Trainers {
    private int trainerId;
    private String name;
    private LocalDate dob;
    private String subject;

    public Trainers() {}

    public Trainers(int trainerId, String name, LocalDate dob, String subject) {
        this.trainerId = trainerId;
        this.name = name;
        this.dob = dob;
        this.subject = subject;
    }

    public int getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(int trainerId) {
        this.trainerId = trainerId;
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

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public String toString() {
        return "Trainer ID: " + trainerId + ", Name: " + name + ", DOB: " + dob + ", Subject: " + subject;
    }
}
