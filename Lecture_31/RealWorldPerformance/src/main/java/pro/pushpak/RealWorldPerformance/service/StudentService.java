package pro.pushpak.RealWorldPerformance.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import pro.pushpak.RealWorldPerformance.model.Department;
import pro.pushpak.RealWorldPerformance.model.Profile;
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

        Department department = new Department();
        department.setName("CSE");

        Profile profile = new Profile();
        profile.setBio("Software Engineer");

        student.setDepartment(department);
        student.setProfile(profile);

        studentRepository.save(student);
    }
}
