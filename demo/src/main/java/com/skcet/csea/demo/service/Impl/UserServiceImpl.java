package com.skcet.csea.demo.service.Impl;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.skcet.csea.demo.model.User;
import com.skcet.csea.demo.repository.UserRepository;
import com.skcet.csea.demo.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    
    @Override
    public User updateUser(int id,User request) throws Exception{

        Optional<User> userExsist = userRepository.
        findById(id);
        User user=userExsist.get();

        if(user==null){
            throw new Exception("User with ID " + id + " not found");
        }
        user.setName(request.getName());
        user.setPassword(request.getPassword());
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(int id) throws Exception{
        if(!userRepository.existsById(id)){
            throw new Exception("User with ID " + id + " not found");
        }
        userRepository.deleteById(id);
    }
}