package com.model;

import java.sql.Date;

public class Guest {
    private int guestId;
    private String name;
    private String jobRole;
    private int batchId;
    private String topic;
    private Date date;

    public Guest() {
    }

    public Guest(int guestId, String name, String jobRole, int batchId, String topic, Date date) {
        this.guestId = guestId;
        this.name = name;
        this.jobRole = jobRole;
        this.batchId = batchId;
        this.topic = topic;
        this.date = date;
    }

    public int getGuestId() {
        return guestId;
    }

    public void setGuestId(int guestId) {
        this.guestId = guestId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getJobRole() {
        return jobRole;
    }

    public void setJobRole(String jobRole) {
        this.jobRole = jobRole;
    }

    public int getBatchId() {
        return batchId;
    }

    public void setBatchId(int batchId) {
        this.batchId = batchId;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Guest [guestId=" + guestId + ", name=" + name + ", jobRole=" + jobRole +
               ", batchId=" + batchId + ", topic=" + topic + ", date=" + date + "]";
    }
}
