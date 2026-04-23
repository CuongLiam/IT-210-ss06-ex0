package com.edupath.model;

import java.time.LocalDate;

public class Course {
    private String code;
    private String name;
    private String level;
    private double price;
    private String description;
    private String teacher;
    private int duration;
    private boolean full;
    private int studentCount;
    private LocalDate startDate;

    public Course() {}

    public Course(String code, String name, String level, double price,
                  String description, String teacher, int duration,
                  boolean full, int studentCount, LocalDate startDate) {
        this.code = code;
        this.name = name;
        this.level = level;
        this.price = price;
        this.description = description;
        this.teacher = teacher;
        this.duration = duration;
        this.full = full;
        this.studentCount = studentCount;
        this.startDate = startDate;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTeacher() {
        return teacher;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public boolean isFull() {
        return full;
    }

    public void setFull(boolean full) {
        this.full = full;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
}