package com.hems.springsecDemo.dao;

import com.hems.springsecDemo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Integer> {
        User findByUsername(String username);
}
