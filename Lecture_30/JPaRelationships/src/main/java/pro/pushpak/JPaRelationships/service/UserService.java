package pro.pushpak.JPaRelationships.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import pro.pushpak.JPaRelationships.model.User;
import pro.pushpak.JPaRelationships.repository.UserRepository;

@Service
public class UserService {

    private UserRepository userRepository;

    UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    //create
    @Transactional
    public void makeUser(User user){
        userRepository.save(user);
    }
}
