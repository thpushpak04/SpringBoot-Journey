package pro.pushpak.HibernateDemoPractice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pro.pushpak.HibernateDemoPractice.service.StudentService;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private StudentService studentService;

    StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    //create
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        studentService.makeStudent(student);

        return
    }
}
