package pro.pushpak.SpringDataJpaDemo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pro.pushpak.SpringDataJpaDemo.model.Student;
import pro.pushpak.SpringDataJpaDemo.service.StudentService;

import java.util.List;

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

        studentService.createStudent(student);
        return ResponseEntity.ok("DONE");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(
            @PathVariable Long id){
        Student student = studentService.fetchStudentById(id);
        return ResponseEntity.ok(student);
    }

    @GetMapping("name/{name}")
    public ResponseEntity<List<Student>> getAllStudent(
            @PathVariable String name){
        List<Student> studentList = studentService.fetchAll(name);
        return ResponseEntity.ok(studentList);
    }
}
