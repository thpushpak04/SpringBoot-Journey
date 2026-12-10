package pro.pushpak.RealWorldPerformance.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pro.pushpak.RealWorldPerformance.model.Student;
import pro.pushpak.RealWorldPerformance.service.StudentService;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private StudentService studentService;

    StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody Student student){
        studentService.makeStudent(student);
        return ResponseEntity.ok("Student created");
    }

    @GetMapping("{id}")
    public ResponseEntity<Student> fetchStudent(@PathVariable Long id){
        Student student = studentService.fetchStudentById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(student);
    }
}
