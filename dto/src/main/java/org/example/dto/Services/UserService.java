package org.example.dto.Services;

import org.example.dto.model.User;
import org.example.dto.model.UserResponse;

import java.util.List;

public interface UserService {
    User saveUser(User user);
        User updateUser(User userid, int UpdatedId);
        User deleteUser(int id);
        List<UserResponse> getallUser();
        User getIdBasedOnUser(int id);
}
