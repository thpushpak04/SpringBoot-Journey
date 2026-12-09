package pro.pushpak.RealWorldPerformance.repository;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;
import pro.pushpak.RealWorldPerformance.model.Student;

@Repository
public class StudentRepository {

    private EntityManager entityManager;

    StudentRepository(EntityManager entityManager){
        this.entityManager=entityManager;
    }

    //create
    public void save(Student student){
        entityManager.persist(student);
    }
}
