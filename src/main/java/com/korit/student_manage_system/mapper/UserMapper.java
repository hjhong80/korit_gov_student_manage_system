package com.korit.student_manage_system.mapper;

import com.korit.student_manage_system.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper
public interface UserMapper {
    Optional<User> findById(Integer userId);
    List<User> findAll();
    Optional<User> findByUsername(String username);
    int addUser(User user);
    int updatePassword(User user);
    int removeUser(Integer userId);
}
