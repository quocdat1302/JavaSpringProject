package com.example.project.baitap3.model;

import java.util.List;

public class Employee {
    private int id;
    private String name;
    private double salary;
    private String gender;      // Giới tính
    private String department;  // Phòng ban
    private List<String> skills; // Kỹ năng

    public Employee() {}

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Các Getter và Setter (Bắt buộc phải có đủ cho tất cả các trường)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }
}