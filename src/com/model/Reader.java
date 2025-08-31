package com.model;

import java.time.LocalDate;

public class Reader {
    private int resultId;
    private String eventName;
    private LocalDate eventDate;
    private String evaluatorName;
    private int batchNumber;
    private int position;

    public Reader(int resultId, String eventName, LocalDate eventDate, String evaluatorName, int batchNumber, int position) {
        this.resultId = resultId;
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.evaluatorName = evaluatorName;
        this.batchNumber = batchNumber;
        this.position = position;
    }

    public int getResultId() {
        return resultId;
    }

    public void setResultId(int resultId) {
        this.resultId = resultId;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public LocalDate getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }

    public String getEvaluatorName() {
        return evaluatorName;
    }

    public void setEvaluatorName(String evaluatorName) {
        this.evaluatorName = evaluatorName;
    }

    public int getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(int batchNumber) {
        this.batchNumber = batchNumber;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "Batch: " + batchNumber +
               " | Evaluator: " + evaluatorName +
               " | Event: " + eventName +
               " | Date: " + eventDate +
               " | Position: " + position;
    }
}
