package org.example.dto.Services;

import org.example.dto.Exception.InvalidCriteria;
import org.example.dto.Repo.UserRepo;
import org.example.dto.model.User;
import org.example.dto.model.UserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public User saveUser(User user) {
        User savedUser= userRepo.save(user);
        return savedUser;
    }

    @Override
    public User updateUser(User user, int exstingId) {
        //Step 1 : User get from dataBase

        User user1= userRepo.findById(exstingId).orElseThrow(()-> new RuntimeException("Not Found selected User"));

        user1.setName(user.getName());
        user1.setCity(user.getCity());
        user1.setAge(user.getAge());

        //Step 2: save user in database

        User user2 = userRepo.save(user1);


        return user2;
    }

    @Override
    public User deleteUser(int id) {
        User findTheId = userRepo.findById(id).orElseThrow(()-> new InvalidCriteria("Id not exist for delete"));
        userRepo.delete(findTheId);
        return findTheId;
    }

    @Override
    public List<UserResponse> getallUser() {

        List<UserResponse> userResponses = new ArrayList<>();
        List<User> allUser= userRepo.findAll();

        for (User user :allUser){
            UserResponse response = new UserResponse();
            response.setName(user.getName());
            response.setCity(user.getCity());
            response.setAge(user.getAge());
            response.setEmail(user.getEmail());

            userResponses.add(response);
        }

        return userResponses;
    }

    @Override
    public User getIdBasedOnUser(int id) {
        Optional<User> userOptional= userRepo.findById(id);
        User user= userOptional.orElseThrow(()->new InvalidCriteria("User Not there for this Id"));
        return user;
    }
}
