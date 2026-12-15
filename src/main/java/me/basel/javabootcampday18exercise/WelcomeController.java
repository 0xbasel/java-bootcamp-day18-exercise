package me.basel.javabootcampday18exercise;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/name")
    public String name() {
        return "My name is Basel Alharbi";
    }

    @GetMapping("/age")
    public String age() {
        return "My age is 24";
    }

    @GetMapping("/check/status")
    public String status() {
        return "Everything OK";
    }

    @GetMapping("/health")
    public String health() {
        return "Server health is up and running";
    }

    @GetMapping("/names")
    public String[] names() {
        return new String[]{"Basel", "Basem", "Ahmed", "Mohammed"};
    }
}
