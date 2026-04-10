package org.example.dto.Controller;

import jakarta.validation.Valid;
import org.example.dto.Exception.ErrorResponse;
import org.example.dto.Services.UserServiceImpl;
import org.example.dto.model.APIResponse;
import org.example.dto.model.User;
import org.example.dto.model.UserResponse;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/users")
public class TodoController {

    @Autowired
    private UserServiceImpl userService;

    private static final Logger logger= LoggerFactory.getLogger(TodoController.class);

    @PostMapping("/create")
    public ResponseEntity<APIResponse> createUser(@Valid @RequestBody User user){
        logger.info("User created");

        User user1= userService.saveUser(user);
//Suppose i want to send message and Object together in the Response
        APIResponse user2= new APIResponse("Saved in DB",user1);
         return  new ResponseEntity<>(user2, HttpStatus.CREATED);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> getAlluser(@PathVariable int userId){
        User user1 = userService.getIdBasedOnUser(userId);

        return new ResponseEntity<>(user1, HttpStatus.OK);
    }
    @PutMapping("/{userId}")
    public ResponseEntity<User> updateUser(@RequestBody User existingUserId, @PathVariable int userId){
        User userNew= userService.updateUser(existingUserId,userId);

        return new ResponseEntity<>(userNew, HttpStatus.OK);
    }

    @DeleteMapping("/{userId}")
    ResponseEntity<User> deletedUser(@PathVariable int userId){
        User deletedUser= userService.deleteUser(userId);

        return new ResponseEntity<>(deletedUser, HttpStatus.OK);


    }
    @GetMapping
    ResponseEntity<List<UserResponse>> findAllUser(){

        List<UserResponse> allUser= userService.getallUser();
        return new ResponseEntity<>(allUser,HttpStatus.OK) ;
    }

}
