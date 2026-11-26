package pro.pushpak.hibernateDemo.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import pro.pushpak.hibernateDemo.entity.Student;

@Repository
public class StudentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    //create
    public void save(Student student){
        entityManager.persist(student);
    }

    //update

    //read
    public Student findById(Long id){
        return entityManager.find(Student.class,id);
    }

    //delete
    public void remove(Student student){
        entityManager.remove(student);
    }
}
