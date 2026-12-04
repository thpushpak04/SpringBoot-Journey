package pro.pushpak.HibernateDemoPractice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pro.pushpak.HibernateDemoPractice.model.Student;
import pro.pushpak.HibernateDemoPractice.service.StudentService;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private StudentService studentService;

    StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    //create
    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody Student student){
        studentService.makeStudent(student);

        return ResponseEntity
                .ok("Saved the data");
    }

    // read
    @GetMapping("/{id}")
    public ResponseEntity<Student> readStudent(@PathVariable Long id){
        Student studentRes = studentService.readStudent(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentRes);
    }

    //update
    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(@RequestBody Student studentReq,
                                                @PathVariable Long id){
        studentService.updateStudent(studentReq,id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Data Updated");
    }

    //delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);

        return ResponseEntity
                .ok("Deleted the data");
    }
}
