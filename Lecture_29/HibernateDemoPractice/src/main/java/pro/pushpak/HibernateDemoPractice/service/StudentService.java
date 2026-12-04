package pro.pushpak.HibernateDemoPractice.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import pro.pushpak.HibernateDemoPractice.model.Student;
import pro.pushpak.HibernateDemoPractice.repository.StudentRepository;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    //create
    @Transactional
    public void makeStudent(Student studentReq){
        studentRepository.save(studentReq);
    }

    //read
    @Transactional
    public Student readStudent(Long id){
        return studentRepository.findById(id);
    }

    //update
    @Transactional
    public void updateStudent(Student studentReq, Long id){
        Student student1 = studentRepository.findById(id);

        if(student1 == null){
            throw new RuntimeException("Student not found");
        }

        student1.setName(studentReq.getName());
        studentRepository.flush(); // this is not required as at the end of this func...
        // as persistence context (hibernate container ) gets changes / difference with the heap memory
        //then it gets update.
        student1.setEmail(studentReq.getEmail());
        studentRepository.flush();
    }

    //delete
    @Transactional
    public void deleteStudent(Long id){
        Student res = studentRepository.findById(id);
        studentRepository.remove(res);
    }
}
