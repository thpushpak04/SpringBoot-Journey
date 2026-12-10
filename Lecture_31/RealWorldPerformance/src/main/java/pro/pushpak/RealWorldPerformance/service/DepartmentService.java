package pro.pushpak.RealWorldPerformance.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import pro.pushpak.RealWorldPerformance.model.Department;
import pro.pushpak.RealWorldPerformance.model.Student;
import pro.pushpak.RealWorldPerformance.repository.DepartmentRepository;
import pro.pushpak.RealWorldPerformance.repository.StudentRepository;

import java.util.List;

@Service
public class DepartmentService {

    private DepartmentRepository departmentRepository;

    //to store student data into student table
    private StudentRepository studentRepository;

    DepartmentService(DepartmentRepository departmentRepository,
                      StudentRepository studentRepository){
        this.departmentRepository=departmentRepository;
        this.studentRepository=studentRepository;
    }

    //create
    @Transactional
    public void makeDepartment(Department department){
        /**Student s1 = new Student();
        s1.setName("Aditya");
        s1.setDepartment(department);

        Student s2 = new Student();
        s2.setName("Rishabh");
        s2.setDepartment(department);

        Student s3 = new Student();
        s3.setName("Shanaya");
        s3.setDepartment(department);

        Student s4 = new Student();
        s4.setName("Karan");
        s4.setDepartment(department);**/

        //department.getStudents().addAll(List.of(s1,s2,s3,s4));
        //storing all students into student list in department

        departmentRepository.save(department);

        /**studentRepository.save(s1);
        studentRepository.save(s2);
        studentRepository.save(s3);
        studentRepository.save(s4);**/

    }

    //delete
    @Transactional
    public void deleteDepartment(Long id){
        Department department = departmentRepository.findById(id);

        departmentRepository.remove(department);
    }


}
