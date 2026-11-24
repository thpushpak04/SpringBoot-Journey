package pro.pushpak.Student.Controller;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pro.pushpak.Student.Service.StudentDataService;
import pro.pushpak.Student.dto.CreateStudentRequestDto;
import pro.pushpak.Student.dto.CreateStudentResponseDto;
import pro.pushpak.Student.dto.UpdateStudentRequestDto;
import pro.pushpak.Student.dto.UpdateStudentResponseDto;
import pro.pushpak.Student.entity.Student;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentDataController {

    StudentDataService studentDataService;

    StudentDataController(StudentDataService studentDataService){
        this.studentDataService = studentDataService;
    }

    //create
    @PostMapping
    public ResponseEntity<CreateStudentResponseDto> createStudent(
            @Valid @RequestBody CreateStudentRequestDto createStudentRequestDto){

        CreateStudentResponseDto result  = StudentDataService.createStudent(createStudentRequestDto);

        if(result == null){
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    //get with id
    @GetMapping("/{roll_no}")
    public ResponseEntity<CreateStudentResponseDto> getStudent(@PathVariable Long roll_no){
        CreateStudentResponseDto responseDto = StudentDataService.findStudent(roll_no);

        if(responseDto == null){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(null);
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(responseDto);
    }

    //readAll
    @GetMapping
    public ResponseEntity<List<CreateStudentResponseDto>> getAllStudent(){
        List<CreateStudentResponseDto> res = studentDataService.findAllStudents();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(res);
    }

    //update
    @PutMapping("/update")
    public ResponseEntity<UpdateStudentResponseDto> updateStudent( @RequestBody UpdateStudentRequestDto updateStudentRequestDto,
                                                                   @RequestParam Long roll_no){
        UpdateStudentResponseDto res =
                StudentDataService.updateStudent(updateStudentRequestDto,roll_no);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(res);
    }

    //delete with roll_no
    @DeleteMapping("/{roll_no}")
    public ResponseEntity<CreateStudentResponseDto> deleteStudent(@PathVariable Long roll_no){
        CreateStudentResponseDto res = studentDataService.deleteStudent(roll_no);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(res);
    }
}
