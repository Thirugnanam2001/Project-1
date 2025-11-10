package com.example.onlineCourse.service.impl;

import com.example.onlineCourse.entities.User;
import com.example.onlineCourse.repository.UserRepository;
import com.example.onlineCourse.repository.file.FileUserRepository;
import com.example.onlineCourse.service.interfaces.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FileUserRepository fileUserRepository;

    @Override
    public boolean isValidUser(User user) {
        User dbUser = getUserByEmail(user.getEmail());
        log.info("DB USER : " +  dbUser);
        if(dbUser!=null && user.getPassword().equals(dbUser.getPassword())){
            user.setId(dbUser.getId());
            user.setName(dbUser.getName());
            user.setRole(dbUser.getRole());
           return true;
        }
        return false;
    }

    public boolean isUserAlreadyExists(String email) {
        User dbUser = getUserByEmail(email);
        if(dbUser!=null){
            return true;
        }
        return false;
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.getUserByEmail(email);
    }

    @Override
    public User save(User user) {
        user = userRepository.save(user);
        fileUserRepository.save(user);
        return user;
    }

    @Override
    public void deleteById(Integer id){
        userRepository.deleteById(id);
        fileUserRepository.deleteById(id);
    }

}