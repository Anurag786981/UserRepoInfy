package org.example.dto.Services;

import org.example.dto.model.User;
import org.example.dto.dtos.UserResponseDto;

import java.util.List;

public interface UserService {
    User saveUser(User user);
        User updateUser(User userid, int UpdatedId);
        User deleteUser(int id);
        List<UserResponseDto> getallUser();
        User getIdBasedOnUser(int id);
        List<User> getAllUserForPagination(int pageNumber , int pageSize);
        List<User> getAllUserForSorting(int pageNumber, int pageSize, String sortBy,String direction);
}
