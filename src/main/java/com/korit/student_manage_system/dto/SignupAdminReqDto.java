package com.korit.student_manage_system.dto;

import com.korit.student_manage_system.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Data
@Builder
@AllArgsConstructor
public class SignupAdminReqDto {
    private String username;
    private String password;

    public User toEntity(BCryptPasswordEncoder bCryptPasswordEncoder) {
        System.out.println(username);
        System.out.println(password);
        return User.builder()
                .username(username)
                .password(bCryptPasswordEncoder.encode(password))
                .build();
    }
}