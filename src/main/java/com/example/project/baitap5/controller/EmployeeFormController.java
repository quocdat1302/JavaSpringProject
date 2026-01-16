package com.example.project.baitap5.controller;

import com.example.project.baitap3.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/baitap5")
public class EmployeeFormController {

    @GetMapping("/add")
    public String showForm(Model model) {
        // Gắn một đối tượng Employee mới để liên kết với form
        model.addAttribute("employee", new Employee());

        // Tạo dữ liệu cho Select Box
        Map<String, String> deptMap = new HashMap<>();
        deptMap.put("CNTT", "Công nghệ thông tin");
        deptMap.put("NS", "Nhân sự");
        deptMap.put("KD", "Kinh doanh");
        model.addAttribute("deptMap", deptMap);

        return "add-employee";
    }

    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Employee employee, Model model) {
        // Dữ liệu từ form sẽ được tự động đổ vào đối tượng employee
        model.addAttribute("empData", employee);
        return "result";
    }
}