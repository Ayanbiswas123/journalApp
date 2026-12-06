package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {
    @Autowired
    private UserService userService;

    @GetMapping("/health-check")
    public String healthCheck(){
        return "OK";
    }

    @PostMapping("/create-user")
    public ResponseEntity<?> createUser(@RequestBody User user){

        User existingUser = userService.findByUserName(user.getUserName());

        if(existingUser != null){
            return new ResponseEntity<>("User Already Exist", HttpStatus.CONFLICT);
        }
        userService.saveEntry(user);
        return new ResponseEntity<>("User Created Successfully",HttpStatus.OK);
    }
}
