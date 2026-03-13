package com.student.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
    private int studentId;
    private String name;
    private String course;
    private String year;

    @Autowired
    public Student(@Value("102") int studentId, @Value("Jane Smith") String name, 
                   @Value("Data Science") String course, @Value("2024") String year) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.year = year;
    }

    @Value("Artificial Intelligence")
    public void setCourse(String course) {
        this.course = course;
    }

    @Value("2025")
    public void setYear(String year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "Student [studentId=" + studentId + ", name=" + name + ", course=" + course + ", year=" + year + "]";
    }
}
