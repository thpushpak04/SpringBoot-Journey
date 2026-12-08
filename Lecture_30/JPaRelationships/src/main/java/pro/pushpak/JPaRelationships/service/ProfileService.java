package pro.pushpak.JPaRelationships.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import pro.pushpak.JPaRelationships.model.Profile;
import pro.pushpak.JPaRelationships.model.User;
import pro.pushpak.JPaRelationships.repository.ProfileRepository;
import pro.pushpak.JPaRelationships.repository.UserRepository;

@Service
public class ProfileService {

    private ProfileRepository profileRepository;
    private UserRepository userRepository;

    ProfileService(ProfileRepository profileRepository,UserRepository userRepository){
        this.profileRepository=profileRepository;
        this.userRepository=userRepository;
    }

    //create
    @Transactional
    public void makeProfile(Profile profile,Long user_id){

        User user = userRepository.find(user_id);

        profile.setUser(user);
        user.setProfile(profile); // mapped by means isko profile kaa ptaa nhi hoga.

        profileRepository.save(profile);
    }

}
