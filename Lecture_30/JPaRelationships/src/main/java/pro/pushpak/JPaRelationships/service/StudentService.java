package pro.pushpak.JPaRelationships.service;

import org.springframework.stereotype.Service;
import pro.pushpak.JPaRelationships.model.Student;
import pro.pushpak.JPaRelationships.repository.StudentRepository;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }
}
