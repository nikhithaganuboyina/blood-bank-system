package com.bloodbank.service;

import com.bloodbank.entity.User;
import java.util.List;

public interface UserService {
    User createUser(User user);
    User getUserById(Integer id);
    User getUserByEmail(String email);
    List<User> getAllUsers();
    void deleteUser(Integer id);
}
