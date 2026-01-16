package com.example.project.baitap4;

import com.example.project.baitap3.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.Arrays;
import java.util.List;

@Controller
public class EmployeeJspController {

    @GetMapping("/baitap4/list-employees")
    public String listEmployees(Model model) {
        List<Employee> list = Arrays.asList(
                new Employee(1, "Nguyễn Văn A", 1500),
                new Employee(2, "Trần Thị B", 800),
                new Employee(3, "Lê Văn C", 1100),
                new Employee(4, "Phạm Mỹ D", 900),
                new Employee(5, "Hoàng Văn E", 2000)
        );

        model.addAttribute("employees", list);
        return "list-employees"; // Sẽ tìm file /WEB-INF/jsp/list-employees.jsp
    }
}