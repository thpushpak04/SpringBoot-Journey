package pro.pushpak.JPaRelationships.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import pro.pushpak.JPaRelationships.model.Department;
import pro.pushpak.JPaRelationships.model.Student;
import pro.pushpak.JPaRelationships.repository.DepartmentRepository;
import pro.pushpak.JPaRelationships.repository.StudentRepository;

@Service
public class DepartmentService {

    private DepartmentRepository departmentRepository;
    private StudentRepository studentRepository;

    DepartmentService(DepartmentRepository departmentRepository,
                      StudentRepository studentRepository){
        this.departmentRepository=departmentRepository;
        this.studentRepository=studentRepository;
    }

    @Transactional
    public void makeDepartment(Department department){
        departmentRepository.save(department);
    }

    @Transactional
    public void makeDepartment(Department department, String studentName){

        Student student = new Student();
        student.setName(studentName);
        student.setDepartment(department);

        department.getStudentList().add(student);
        // added a new student into
        //list of students at department

        studentRepository.save(student); // student bhi toh save krna hai
        departmentRepository.save(department); // and department bhi save krna hai
    }
}
