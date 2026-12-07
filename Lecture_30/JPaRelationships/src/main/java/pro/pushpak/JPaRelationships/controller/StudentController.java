package pro.pushpak.JPaRelationships.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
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
            @RequestBody Student student,
            @RequestParam Long dept_Id){

        studentService.makeStudent(student,dept_Id);
        return ResponseEntity.ok("in progress");
    }

    @PostMapping("/withdept")
    public ResponseEntity<String> createStudent(
            @RequestBody Student student,
            @RequestParam String dept_name){

        studentService.makeStudent(student,dept_name);
        return ResponseEntity.ok("in progress");
    }
}
