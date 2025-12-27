package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.User;

public interface UserService {

    User createUser(User user);

    List<User> getAllUsers();

    User getUserById(long id);
    User updateUser(long id,User usr);
    List<User> getUserByRole(String role);
    List<User> getByUserNameandRole(String username,String role);
    boolean deleteUser(long id);
}
