package pro.pushpak.RealWorldPerformance.repository;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;
import pro.pushpak.RealWorldPerformance.model.Profile;

@Repository
public class ProfileRepository {

    private EntityManager entityManager;

    ProfileRepository(EntityManager entityManager){
        this.entityManager=entityManager;
    }

    //save
    public void save(Profile profile){
        entityManager.persist(profile);
    }
}
