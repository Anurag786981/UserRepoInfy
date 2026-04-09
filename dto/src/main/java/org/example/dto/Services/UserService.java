package org.example.dto.Services;

import org.example.dto.model.User;

import java.util.List;

public interface UserService {
    User saveUser(User user);
        User updateUser(User userid, int UpdatedId);
        User deleteUser(int id);
        List<User> getallUser();
        User getIdBasedOnUser(int id);
}
