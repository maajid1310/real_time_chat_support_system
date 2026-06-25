package com.skcet.csea.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.skcet.csea.demo.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {


    boolean existsByEmail(String email);

}