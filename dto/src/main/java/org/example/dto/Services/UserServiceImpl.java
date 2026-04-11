package org.example.dto.Services;

import org.example.dto.Exception.InvalidCriteria;
import org.example.dto.Repo.UserRepo;
import org.example.dto.model.User;
import org.example.dto.dtos.UserResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public User saveUser(User user) {
        User savedUser= userRepo.save(user);

        //Mapper implemented
        UserResponseDto userResponse = modelMapper.map(user, UserResponseDto.class);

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
    public List<UserResponseDto> getallUser() {

        // Normal call
      //  List<User> allUser= userRepo.findAll();

        // DTO Implementation
        List<UserResponseDto> userResponses = new ArrayList<>();
        List<User> allUser= userRepo.findAll();

        for (User user :allUser){
            UserResponseDto response = new UserResponseDto();
            response.setName(user.getName());
            response.setCity(user.getCity());
            response.setAge(user.getAge());
            response.setEmail(user.getEmail());
            response.setId(user.getId());

            userResponses.add(response);
        }

        return userResponses;
    }

    @Override
    @Cacheable(value = "Raghu",key = "#id")
    public User getIdBasedOnUser(int id) {
        Optional<User> userOptional= userRepo.findById(id);
        System.out.println("Fetching from DB....");
        User user= userOptional.orElseThrow(()->new InvalidCriteria("User Not there for this Id"));
        return user;
    }

    @Override
    public List<User> getAllUserForPagination(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber,pageSize);

        Page<User> page = userRepo.findAll(pageable);

        List<User> users= page.getContent();
        return users;
    }

    @Override
    public List<User> getAllUserForSorting(int pageNumber, int pageSize, String sortBy, String direction) {
        Sort sort;
        if (direction.equalsIgnoreCase("desc")){
            sort = Sort.by(sortBy).descending();
        }else if(direction.equalsIgnoreCase("asc")){
            sort= Sort.by(sortBy).ascending();
        }else{
            throw new IllegalArgumentException("Invalid Sorting");
        }
        Pageable pageble = PageRequest.of(pageNumber,pageSize,sort);
        Page<User> page = userRepo.findAll(pageble);

        List<User> user1 = page.getContent();
        return user1;
    }

}
