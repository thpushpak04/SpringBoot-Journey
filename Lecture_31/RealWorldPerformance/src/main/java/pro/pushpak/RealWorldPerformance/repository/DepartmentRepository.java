package pro.pushpak.RealWorldPerformance.repository;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;
import pro.pushpak.RealWorldPerformance.model.Department;

@Repository
public class DepartmentRepository {

    private EntityManager entityManager;

    DepartmentRepository(EntityManager entityManager){
        this.entityManager=entityManager;
    }

    //create
    public void save(Department department){
        entityManager.persist(department);
    }

    //find
    public Department findById(Long id){
        return entityManager.find(Department.class,id);
    }

    public void remove(Department department){
        entityManager.remove(department);
    }
}
