package pro.pushpak.RealWorldPerformance.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import pro.pushpak.RealWorldPerformance.model.Student;
import pro.pushpak.RealWorldPerformance.repository.StudentRepository;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    //create
    @Transactional
    public void makeStudent(Student student){
        studentRepository.save(student);
    }
}
