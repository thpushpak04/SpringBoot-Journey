package pro.pushpak.SpringDataJpaDemo.service;

import org.springframework.stereotype.Service;
import pro.pushpak.SpringDataJpaDemo.repository.StudentRepository;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }
}
