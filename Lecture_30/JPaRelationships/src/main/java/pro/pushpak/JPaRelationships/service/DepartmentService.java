package pro.pushpak.JPaRelationships.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import pro.pushpak.JPaRelationships.model.Department;
import pro.pushpak.JPaRelationships.repository.DepartmentRepository;

@Service
public class DepartmentService {

    private DepartmentRepository departmentRepository;

    DepartmentService(DepartmentRepository departmentRepository){
        this.departmentRepository=departmentRepository;
    }

    @Transactional
    public void makeDepartment(Department department){
        departmentRepository.save(department);
    }
}
