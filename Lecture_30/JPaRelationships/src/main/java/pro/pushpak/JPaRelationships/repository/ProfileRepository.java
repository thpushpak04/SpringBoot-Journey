package pro.pushpak.JPaRelationships.repository;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;
import pro.pushpak.JPaRelationships.model.Profile;

@Repository
public class ProfileRepository {

    private EntityManager entityManager;

    ProfileRepository(EntityManager entityManager){
        this.entityManager=entityManager;
    }

    public void save(Profile profile){
        entityManager.persist(profile);
    }
}
