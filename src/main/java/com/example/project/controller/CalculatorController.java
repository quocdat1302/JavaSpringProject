package com.example.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {

    // Hiển thị trang máy tính khi truy cập vào localhost:8080/
    @GetMapping("/calculator")
    public String index() {
        return "calculator";
    }

    // Xử lý dữ liệu gửi lên từ Form
    @PostMapping("/calculate")
    public String calculate(
            @RequestParam("num1") double a,
            @RequestParam("num2") double b,
            @RequestParam("operator") String operator,
            Model model) {

        double result = 0;
        try {
            switch (operator) {
                case "add":      result = a + b; break;
                case "subtract": result = a - b; break;
                case "multiply": result = a * b; break;
                case "divide":
                    if (b == 0) throw new ArithmeticException("Không thể chia cho số 0!");
                    result = a / b;
                    break;
            }
            model.addAttribute("result", result);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }

        // Trả về lại trang calculator.html cùng với kết quả
        return "calculator";
    }
}
