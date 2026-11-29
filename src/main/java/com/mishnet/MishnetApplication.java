package com.mishnet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@SpringBootApplication
public class MishnetApplication {

    public static void main(String[] args) {
        SpringApplication.run(MishnetApplication.class, args);
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("businessName", "MISHNET HOME FIBRE");
        model.addAttribute("slogan", "Experience Smooth Online");
        model.addAttribute("phone", "0740168816");

        return "index";
    }

    @GetMapping("/about")
    public String about() {
        return "redirect:/#about";
    }

    @GetMapping("/contact")
    public String contact() {
        return "redirect:/#contact";
    }
}