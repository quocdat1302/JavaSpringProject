    package com.example.project.baitap3.model;

    import java.util.List;

    import jakarta.persistence.*;
    import jakarta.validation.constraints.*;
    @Entity
    @Table(name = "tbl_employee")
    public class Employee {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;
        @NotBlank(message = "Họ tên không được để trống")
        @Size(min = 5, message = "Họ tên phải có nhất 5 ký tự")
        private String name;

        @Min(value = 100, message = "Lương tối thiểu phải là 100")
        private double salary;

        @NotBlank(message = "Email không được để trống")
        @Email(message = "Email không đúng định dạng (ví dụ: abc@gmail.com)")
        private String email;

        private String gender;
        private String department;
        @ElementCollection
        @CollectionTable(name = "employee_skills", joinColumns = @JoinColumn(name = "employee_id"))
        @Column(name = "skill_name")
        private List<String> skills;
        public Employee() {}

        // Thêm cái này để fix lỗi ở EmployeeJspController
        public Employee(int id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        public Employee(int id, String name, double salary, String email) {
            this.id = id;
            this.name = name;
            this.salary = salary;
            this.email = email;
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
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }