package pro.pushpak.JPaRelationships.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pro.pushpak.JPaRelationships.model.Student;
import pro.pushpak.JPaRelationships.service.StudentService;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private StudentService studentService;

    StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    @PostMapping
    public ResponseEntity<String> createStudent(
            @RequestBody Student student){

        studentService.makeStudent(student);
        return ResponseEntity.ok("in progress");
    }
}
