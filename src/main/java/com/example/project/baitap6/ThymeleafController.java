package com.example.project.baitap6;

import com.example.project.baitap3.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/baitap6")
public class ThymeleafController {

    // 1. Hiển thị danh sách nhân viên bằng Thymeleaf
    @GetMapping("/list")
    public String listEmployees(Model model) {
        List<Employee> list = Arrays.asList(
                new Employee(1, "Lê Tấn Quốc Đạt", 1600),
                new Employee(2, "Nguyễn Văn A", 900),
                new Employee(3, "Trần Thị B", 1100),
                new Employee(4, "Phạm Mỹ D", 1400),
                new Employee(5, "Hoàng Văn E", 2000)
        );
        model.addAttribute("employees", list);
        // Trỏ đến file src/main/resources/templates/list-employees.html
        return "list-employees";
    }

    // 2. Hiển thị form thêm mới nhân viên bằng Thymeleaf
    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("employee", new Employee());

        // Chuẩn bị dữ liệu Map cho Select box Phòng ban
        Map<String, String> departments = new HashMap<>();
        departments.put("CNTT", "Công nghệ thông tin");
        departments.put("NS", "Nhân sự");
        departments.put("KD", "Kinh doanh");
        model.addAttribute("deptMap", departments);

        // Trỏ đến file src/main/resources/templates/add-employee.html
        return "add-employee";
    }

    // 3. Xử lý lưu form và hiển thị kết quả
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Employee employee, Model model) {
        model.addAttribute("empData", employee);
        // Trỏ đến file src/main/resources/templates/result-thymeleaf.html
        return "result-thymeleaf";
    }
}