package me.basel.javabootcampday18exercise;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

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

    // --- extra endpoints ---

    // returns Java Bootcamp on /bootcamp endpoint
    @GetMapping("/bootcamp")
    public String bootcamp() {
        return "Java Bootcamp";
    }

    // returns list of grades on /grades endpoint
    @GetMapping("/grades")
    public List<Integer> grades() {
        return List.of(100, 90, 80, 85);
    }

    // returns email on /email endpoint
    @GetMapping("/email")
    public String email() {
        return "baselalharbi@gmail.com";
    }

    // returns gender on /gender endpoint
    @GetMapping("/gender")
    public String gender() {
        return "Male";
    }

    // returns employment status on /employment-status endpoint
    @GetMapping("/employment-status")
    public boolean employmentStatus() {
        return false;   // true -> has a job, false -> no job
    }

    // returns id on /id endpoint
    @GetMapping("/id")
    public String id() {
        return "1110000111";
    }

    // returns phone number on /phone-number endpoint
    @GetMapping("/phone-number")
    public String phoneNumber() {
        return "0590001111";
    }

}
