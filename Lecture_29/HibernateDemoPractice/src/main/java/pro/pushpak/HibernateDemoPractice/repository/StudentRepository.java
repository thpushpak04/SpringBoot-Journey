package pro.pushpak.HibernateDemoPractice.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import pro.pushpak.HibernateDemoPractice.model.Student;

@Repository
public class StudentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    //create
    public void save(Student student){
        entityManager.persist(student);
    }

    //read
    public Student findById(Long id){
        Student s1 = entityManager.find(Student.class, id);

        return s1;
    }

    // delete
    public void remove(Student student) {
        entityManager.remove(student);
    }

    public void detach(Student student) {
        entityManager.detach(student);
    }

    public Student attachAgain(Student student) {
        return entityManager.merge(student);
    }

    public void flush() {
        entityManager.flush();
    }
}
