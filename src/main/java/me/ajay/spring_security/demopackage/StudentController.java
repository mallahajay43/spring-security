package me.ajay.spring_security.demopackage;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {
    private static final Logger log = LoggerFactory.getLogger(StudentController.class);
    private List<Student> students = new ArrayList<>(List.of(
            new Student(1, "user1", "password1"),
            new Student(2, "user2", "password2")
    ));

    @GetMapping("/students")
    public List<Student> allStudents() {
        return students;
    }

    @GetMapping("/csrf-token")
    public CsrfToken getCsrf(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/students")
    public ResponseEntity<Student> saveStudent(@RequestBody Student student) {
        try {
            students.add(student);
            return new ResponseEntity<>(student, HttpStatus.OK);
        }catch (Exception exception) {
            log.error("Unable to save student data");
            return new ResponseEntity<>(student, HttpStatus.BAD_GATEWAY);
        }
    }
}
