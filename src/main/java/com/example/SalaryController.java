
package com.example;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SalaryController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/calculate")
    public String calculate(
            @RequestParam double basicSalary,
            Model model) {

        EmployeeSalary employee = new EmployeeSalary();

        double hra = employee.calculateHRA(basicSalary);
        double da = employee.calculateDA(basicSalary);
        double gross = employee.calculateGrossSalary(basicSalary);
        double net = employee.calculateNetSalary(basicSalary);

        model.addAttribute("basicSalary", basicSalary);
        model.addAttribute("hra", hra);
        model.addAttribute("da", da);
        model.addAttribute("gross", gross);
        model.addAttribute("net", net);

        return "index";
    }
}
