package com.srms.model;

public class Student {
    private int id;
    private String rollNo;
    private String name;
    private String course;
    private int semester;
    private String email;
    private String phone;

    public Student() {
    }

    public Student(int id, String rollNo, String name, String course, int semester, String email, String phone) {
        this.id = id;
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.semester = semester;
        this.email = email;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return String.format("%-5d %-12s %-22s %-12s %-8d %-24s %-14s",
                id, rollNo, name, course, semester, nullable(email), nullable(phone));
    }

    private String nullable(String value) {
        return value == null ? "-" : value;
    }
}
