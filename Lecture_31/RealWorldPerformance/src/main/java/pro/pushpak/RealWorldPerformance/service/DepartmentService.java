package pro.pushpak.RealWorldPerformance.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import pro.pushpak.RealWorldPerformance.model.Department;
import pro.pushpak.RealWorldPerformance.repository.DepartmentRepository;

@Service
public class DepartmentService {

    private DepartmentRepository departmentRepository;

    DepartmentService(DepartmentRepository departmentRepository){
        this.departmentRepository=departmentRepository;
    }

    //create
    @Transactional
    public void makeDepartment(Department department){
        departmentRepository.save(department);
    }

}
