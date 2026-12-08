package pro.pushpak.JPaRelationships.repository;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import pro.pushpak.JPaRelationships.model.User;

@Repository
public class UserRepository {

    private EntityManager entityManager;

    UserRepository(EntityManager entityManager){
        this.entityManager=entityManager;
    }

    //save
    public void save(User user){
        entityManager.persist(user);
    }

    //find
    public User find(Long id){
        return entityManager.find(User.class,id);
    }
}
