package re.mini_project_ss9.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import re.mini_project_ss9.model.LoanRequest;

@Controller
@RequestMapping("/loans")
public class LoanController {
        @GetMapping("/login")
        public String login() {
            return "login";
        }

        @GetMapping("/home")
        public String userHome(Model model) {
            model.addAttribute("loanRequest", new LoanRequest());
            return "user-home";
        }

        @PostMapping("/add")
        public String addLoan(@Valid @ModelAttribute("loanRequest") LoanRequest loanRequest,
                              BindingResult bindingResult,
                              Model model) {
            if (bindingResult.hasErrors()) {
                return "user-home";
            }

            return "redirect:/loans/home";
        }

    @GetMapping("/dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        String role = (String) session.getAttribute("userRole");
        if (!"ADMIN".equals(role)) {
            return "redirect:/loans/login";
        }

        // REQ-A02:
        model.addAttribute("message", "Chào mừng Admin đến với hệ thống quản lý Lab!");
        return "admin-dashboard";
    }


    @PostMapping("/login")
    public String handleLogin(@RequestParam("username") String username,
                              @RequestParam("password") String password,
                              HttpSession session,
                              Model model) {

        if ("admin".equals(username) && "123456".equals(password)) {
            session.setAttribute("userRole", "ADMIN");
            session.setAttribute("username", "Lab Admin");
            return "redirect:/loans/dashboard";
        }
        else if ("sinhvien".equals(username) && "123456".equals(password)) {
            session.setAttribute("userRole", "STUDENT");
            session.setAttribute("username", username);
            return "redirect:/loans/home";
        }

        return "redirect:/loans/login?error";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/loans/login?logout";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model, HttpSession session) {
        return "admin-dashboard";
    }
}
