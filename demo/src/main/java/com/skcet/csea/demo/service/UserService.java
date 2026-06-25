package com.skcet.csea.demo.service;

import java.util.List;

import com.skcet.csea.demo.model.User;

public interface UserService {

    User saveUser(User user);

    List<User> getAllUsers();

    User updateUser(int id, User request) throws Exception;

    void deleteUser(int id) throws Exception;

}