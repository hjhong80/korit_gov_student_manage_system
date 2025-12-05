package com.korit.student_manage_system.repository;

import com.korit.student_manage_system.entity.User;
import com.korit.student_manage_system.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserRepository {
    private final UserMapper userMapper;

    public Optional<User> findById(Integer userId) {
        System.out.println("UserRepository : findById");
        return userMapper.findById(userId);
    }

    public Optional<User> findByUsername(String username) {
        System.out.println("UserRepository : findByUsername");
        return userMapper.findByUsername(username);
    }

    public List<User> findAll() {
        return userMapper.findAll();
    }

    public Optional<User> addUser(User user) {
        System.out.println("UserRepository : addUser");
        try {
            int result = userMapper.addUser(user);
            System.out.println("addUser - userId : " + result);
        } catch (DuplicateKeyException e) {
            return Optional.empty();
        }
        return Optional.of(user);
    }

    public int updatePassword(User user) {
        return userMapper.updatePassword(user);
    }

    public int removeUser(int userId) {
        return userMapper.removeUser(userId);
    }
}