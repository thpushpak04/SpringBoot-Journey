package pro.pushpak.SpringDataJpaDemo.service;

import org.springframework.stereotype.Service;
import pro.pushpak.SpringDataJpaDemo.model.Student;
import pro.pushpak.SpringDataJpaDemo.repository.StudentRepository;

import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    public void createStudent(Student student){
        studentRepository.save(student);
    }

    public Student fetchStudentById(Long id){
        Optional<Student> res = studentRepository.findById(id);

        if(res.isEmpty()){
            return null;
        }

        return res.get();
    }

}
