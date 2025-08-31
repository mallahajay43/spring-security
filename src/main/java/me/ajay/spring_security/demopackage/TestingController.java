package me.ajay.spring_security.demopackage;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestingController {

    @GetMapping("/")
    public String greet(HttpServletRequest request) {
        return "Welcome to the application & your session id is: " + request.getSession().getId();
    }
}
