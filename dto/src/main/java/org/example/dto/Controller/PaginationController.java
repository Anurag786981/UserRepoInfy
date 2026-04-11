package org.example.dto.Controller;

import org.example.dto.Services.UserServiceImpl;
import org.example.dto.dtos.UserResponseDto;
import org.example.dto.model.APIResponse;
import org.example.dto.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usersPaging")
public class PaginationController {

    @Autowired
    UserServiceImpl userRepo;

    @PostMapping("/create")
    public ResponseEntity<APIResponse> createUser(@RequestBody User user){

        User user1 = userRepo.saveUser(user);
        APIResponse userResponse = new APIResponse("User created in Page Controller ",user1);

        return new ResponseEntity<>(userResponse, HttpStatus.CREATED);

    }

   /* @GetMapping
    public ResponseEntity<UserResponseDto> getallUser(@RequestParam("pageNumber") int pageNumber,
    @RequestParam("pageSize") int pagesize)
    {

    }*/
    // If User is not intersted in giving this Page number

    @GetMapping("/GetAllPages")
    public ResponseEntity<List<User>>
    getallUser(@RequestParam(value = "pageNumber", defaultValue = "0",required = false) int pageNumber,
               @RequestParam(value = "pageSize",defaultValue = "0",required = false) int pageSize){
        List<User> user1 = userRepo.getAllUserForPagination( pageNumber,pageSize);

        return  new ResponseEntity<>(user1,HttpStatus.OK);
    }

    //Sorting for API

    @GetMapping("/getAllUserForSorting")
    public ResponseEntity<List<User>>
    getAllUserSorting(@RequestParam(value= "pagenumber", defaultValue = "0",required = false) int pageNumber,
                      @RequestParam(value="pageSize",defaultValue = "0", required = false) int pageSize ,
                      @RequestParam(value="sortBy",defaultValue = "name", required = false) String sortBy,
                      @RequestParam(value="direction",defaultValue = "asc", required = false) String direction){
        List<User> user1 = userRepo.getAllUserForSorting(pageNumber,pageSize,sortBy,direction);

        return new ResponseEntity<>(user1, HttpStatus.OK);
    }
}
