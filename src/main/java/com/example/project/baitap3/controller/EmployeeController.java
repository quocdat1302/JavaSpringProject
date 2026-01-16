package com.example.project.baitap3.controller;

import com.example.project.baitap3.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class EmployeeController {

    private static List<Employee> employeeList = new ArrayList<>(Arrays.asList(
            new Employee(1, "Lê Tấn Quốc Đạt", 1600.0, "dat@gmail.com"),
            new Employee(2, "Nguyễn Văn A", 1000.0, "a@gmail.com"),
            new Employee(3, "Trần Thị B", 1200.0, "b@gmail.com"),
            new Employee(4, "Lê Văn C", 1100.0, "c@gmail.com"),
            new Employee(5, "Phạm Mỹ D", 1500.0, "d@gmail.com")
    ));

    @GetMapping("/employee")
    public String showEmployee(Model model) {
        // Gửi danh sách dùng chung này sang giao diện
        model.addAttribute("employeeList", employeeList);

        // Tạo 1 nhân viên duy nhất để hiển thị demo (nếu cần)
        if (!employeeList.isEmpty()) {
            model.addAttribute("singleEmployee", employeeList.get(0));
        }

        return "employee-view";
    }
}