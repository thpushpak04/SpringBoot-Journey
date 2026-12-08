package pro.pushpak.JPaRelationships.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pro.pushpak.JPaRelationships.model.Profile;
import pro.pushpak.JPaRelationships.service.ProfileService;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private ProfileService profileService;

    ProfileController(ProfileService profileService){
        this.profileService=profileService;
    }

    @PostMapping
    public ResponseEntity<String> createProfile(@RequestBody Profile profile,
                                                @RequestParam Long user_id){
        profileService.makeProfile(profile,user_id);
        return ResponseEntity.ok("Profile created");
    }
}
