package pro.pushpak.JPaRelationships.repository;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import pro.pushpak.JPaRelationships.model.Department;

@Repository
public class DepartmentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(Department department){
        entityManager.persist(department);
    }

    public Department getDepartmentById(Long id){
        return entityManager.find(Department.class, id);
    }
}
