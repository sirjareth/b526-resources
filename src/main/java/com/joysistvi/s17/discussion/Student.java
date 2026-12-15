package com.joysistvi.s17.discussion;

public class Student {

    private int studId;
    private String name;
    private String course;
    private int yearLevel;

    public Student(int studId, String name, String course, int yearLevel) {
        this.studId = studId;
        this.name = name;
        this.course = course;
        this.yearLevel = yearLevel;
    }

    public int getStudId() {
        return studId;
    }

    public void setStudId(int studId) {
        this.studId = studId;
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

    public int getYearLevel() {
        return yearLevel;
    }

    public void setYearLevel(int yearLevel) {
        this.yearLevel = yearLevel;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studId=" + studId +
                ", name='" + name + '\'' +
                ", course='" + course + '\'' +
                ", yearLevel=" + yearLevel +
                '}';
    }
}
