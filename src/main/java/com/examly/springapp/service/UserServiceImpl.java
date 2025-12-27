package com.examly.springapp.service;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public User createUser(User user){
        return userRepo.save(user);
    }
    @Override
    public User updateUser(long id,User usr){
        User exist=userRepo.findById(id).orElse(null);
        if(exist==null)return null;
        exist.setUsername(usr.getUsername());
        exist.setEmail(usr.getEmail());
        exist.setRole(usr.getRole());
        return userRepo.save(exist);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public User getUserById(long id) {
        return userRepo.findById(id).orElse(null);
    }

    @Override
    public boolean deleteUser(long id) {
        if(userRepo.existsById(id)){
            userRepo.deleteById(id);
            return true;
        }
        return false;
    }
    @Override
    public List<User> getUserByRole(String role){
        if(role==null||role.trim().isEmpty())return Collections.emptyList();
        else return userRepo.findByRole(role);
    }
    @Override
    public List<User> getByUserNameandRole(String name,String role){
        return userRepo.findByUsernameAndRole(name,role);

    }
}    
