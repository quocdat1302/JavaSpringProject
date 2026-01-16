package com.example.project.baitap3.controller;


import com.example.project.baitap3.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class EmployeeController {

    @GetMapping("/employee")
    public String showEmployee(Model model) {
        // 1. Tạo 1 nhân viên duy nhất
        Employee emp = new Employee(1, "Le tan quoc dat", 1500.0);
        model.addAttribute("singleEmployee", emp);

        // 2. Thử thách: Tạo danh sách 5 nhân viên
        List<Employee> list = Arrays.asList(
                new Employee(1, "Nguyễn Văn A", 1000),
                new Employee(2, "Trần Thị B", 1200),
                new Employee(3, "Lê Văn C", 1100),
                new Employee(4, "Phạm Mỹ D", 1500),
                new Employee(5, "Hoàng Văn E", 1350)
        );
        model.addAttribute("employeeList", list);

        return "employee-view";
    }
}