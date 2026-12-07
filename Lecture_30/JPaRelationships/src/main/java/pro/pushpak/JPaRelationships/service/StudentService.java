package pro.pushpak.JPaRelationships.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import pro.pushpak.JPaRelationships.model.Department;
import pro.pushpak.JPaRelationships.model.Student;
import pro.pushpak.JPaRelationships.repository.DepartmentRepository;
import pro.pushpak.JPaRelationships.repository.StudentRepository;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    private DepartmentRepository departmentRepository;

    StudentService(StudentRepository studentRepository,
                   DepartmentRepository departmentRepository){

        this.studentRepository=studentRepository;
        this.departmentRepository=departmentRepository;
    }

    @Transactional
    public void makeStudent(Student student, Long deptId){

        // as we know we cant directly store department object into sql database
        // so we use department_id as a foreign key and primary concept and join concept
        // so now we will first get department using the dept_id.

        Department department = departmentRepository.getDepartmentById(deptId);

        student.setDepartment(department);

        studentRepository.save(student);
    }

    @Transactional
    public void makeStudent(Student student, String dept_name){

        Department department = new Department();
        department.setName(dept_name);

        departmentRepository.save(department);

        student.setDepartment(department);

        studentRepository.save(student);

    }
}
