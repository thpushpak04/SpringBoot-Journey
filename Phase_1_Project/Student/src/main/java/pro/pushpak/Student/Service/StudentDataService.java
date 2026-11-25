package pro.pushpak.Student.Service;

import org.springframework.stereotype.Service;
import pro.pushpak.Student.Repository.StudentDataRepository;
import pro.pushpak.Student.dto.CreateStudentRequestDto;
import pro.pushpak.Student.dto.CreateStudentResponseDto;
import pro.pushpak.Student.dto.UpdateStudentRequestDto;
import pro.pushpak.Student.dto.UpdateStudentResponseDto;
import pro.pushpak.Student.entity.Student;
import pro.pushpak.Student.exception.DuplicateStudentException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class StudentDataService {
    private static StudentDataRepository studentDataRepository;

    StudentDataService(StudentDataRepository studentDataRepository){
        this.studentDataRepository=studentDataRepository;
    }

    // create student method;
    public static CreateStudentResponseDto createStudent(CreateStudentRequestDto createStudentRequestDto){
        Student studentres = mapToEntity(createStudentRequestDto);
        String email_id = studentres.getEmail();

        if(emailExists(email_id)){
            throw new DuplicateStudentException("Student with email "+ studentres.getEmail()+ " already exists");
        }

        return mapTODto(studentDataRepository.save(studentres));

    }

    //find student by id
    public static CreateStudentResponseDto findStudent(Long id){

       Student result = studentDataRepository
               .findById(id)
               .orElseThrow(()-> new NoSuchElementException("this value "+id+" is not present"));

       return mapTODto(result);
    }

    //findAll students
    public List<CreateStudentResponseDto> findAllStudents(){
        List<Student> res = studentDataRepository.findAll();

        List<CreateStudentResponseDto> responseDto = mapTOListDto(res);

        return responseDto;
    }

    //update students
    public static UpdateStudentResponseDto updateStudent(UpdateStudentRequestDto updateStudentRequestDto, Long roll_no){

        //Step 1 :- store the object using by id
        Optional<Student> result = studentDataRepository.findById(roll_no);
        Student res = result.get();

        //Step 2 :- set allowed and required things of that object using request given by user
        res.setName(updateStudentRequestDto.getName());
        res.setCourse(updateStudentRequestDto.getCourse());

        // step 3 :- save the data
        studentDataRepository.save(res);

        return mapToUpdateResponseDto(res);
    }

    //delete Student
    public CreateStudentResponseDto deleteStudent(Long roll_no){

        Optional<Student> result = studentDataRepository.findById(roll_no);
        studentDataRepository.deleteById(roll_no);

        return mapTODto(result.get());
    }


    //conversion from Student entity to Response DTO
    public static CreateStudentResponseDto mapTODto(Student student){
        CreateStudentResponseDto createStudentResponseDto = new CreateStudentResponseDto();

        createStudentResponseDto.setName(student.getName());
        createStudentResponseDto.setRoll_no(student.getRollNo());
        createStudentResponseDto.setCourse(student.getCourse());
        createStudentResponseDto.setEmail(student.getEmail());
        createStudentResponseDto.setSchoolName(student.getSchoolName());
        createStudentResponseDto.setResult(true);

        return createStudentResponseDto;
    }

    //Conversion from list to DTO WITH list of data
    public static List<CreateStudentResponseDto> mapTOListDto(List<Student> students){

        CreateStudentResponseDto createStudentResponseDto = new CreateStudentResponseDto();

        //most imp code as I have to Learn DSA too
        return students.stream()
                .map(StudentDataService::mapTODto)
                .toList();
    }


    public static UpdateStudentResponseDto mapToUpdateResponseDto(Student res){

        // step 4 :- Object creation for object
        UpdateStudentResponseDto updateStudentResponseDto = new UpdateStudentResponseDto();

        // set the response
        updateStudentResponseDto.setCourse(res.getCourse());
        updateStudentResponseDto.setEmail(res.getEmail());
        updateStudentResponseDto.setName(res.getName());
        updateStudentResponseDto.setSchoolName(res.getSchoolName());
        updateStudentResponseDto.setRoll_no(res.getRollNo());
        updateStudentResponseDto.setFeesPaid(res.getFeesPaid());
        updateStudentResponseDto.setDataCreated(res.getDataCreated());

        return updateStudentResponseDto;

    }


    //conversion from Request DTO to Student Entity
    public static Student mapToEntity(CreateStudentRequestDto createStudentRequestDto){
        Student student = new Student();

        student.setCourse(createStudentRequestDto.getCourse());
        student.setDataCreated(LocalDateTime.now());
        student.setEmail(createStudentRequestDto.getEmail());
        student.setFeesPaid(true);
        student.setName(createStudentRequestDto.getName());
        student.setSchoolName("Kendriya Vidyalaya");

        return student;
    }

    //checking whether same email exists in DB or not>>>
    public static boolean emailExists(String email){
        return studentDataRepository.existsByEmail(email);
    }


}
