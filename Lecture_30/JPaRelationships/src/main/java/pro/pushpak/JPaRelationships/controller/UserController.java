package pro.pushpak.JPaRelationships.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pro.pushpak.JPaRelationships.model.User;
import pro.pushpak.JPaRelationships.service.UserService;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private UserService userService;

    UserController(UserService userService){
        this.userService=userService;
    }

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody User user){
        userService.makeUser(user);
        return ResponseEntity.ok("User Created");
    }
}
