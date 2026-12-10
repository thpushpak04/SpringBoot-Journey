package pro.pushpak.RealWorldPerformance.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import pro.pushpak.RealWorldPerformance.model.Department;
import pro.pushpak.RealWorldPerformance.model.Profile;
import pro.pushpak.RealWorldPerformance.model.Student;
import pro.pushpak.RealWorldPerformance.repository.DepartmentRepository;
import pro.pushpak.RealWorldPerformance.repository.ProfileRepository;
import pro.pushpak.RealWorldPerformance.repository.StudentRepository;

@Service
public class StudentService {

    private StudentRepository studentRepository;
    private DepartmentRepository departmentRepository;
    private ProfileRepository profileRepository;

    StudentService(StudentRepository studentRepository,
                   DepartmentRepository departmentRepository,
                   ProfileRepository profileRepository){

        this.departmentRepository=departmentRepository;
        this.studentRepository=studentRepository;
        this.profileRepository=profileRepository;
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

        departmentRepository.save(department);
        profileRepository.save(profile);    //first perisist your dependent tranisent data then persist imp data atlast

        studentRepository.save(student);
    }

    //get
    public Student fetchStudentById(Long id){
        System.out.println("Created student");
        Student s1 = studentRepository.findById(id);
        System.out.println("Lazily student created");

        Department dp = s1.getDepartment();
        System.out.println("Lazily department created");

        Profile pf = s1.getProfile();
        System.out.println("Profile department created");

        return s1;

    }
}
