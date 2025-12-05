package com.korit.student_manage_system.service;

import com.korit.student_manage_system.dto.ApiRespDto;
import com.korit.student_manage_system.dto.SigninReqDto;
import com.korit.student_manage_system.dto.SignupAdminReqDto;
import com.korit.student_manage_system.dto.SignupStudentReqDto;
import com.korit.student_manage_system.entity.User;
import com.korit.student_manage_system.entity.UserRole;
import com.korit.student_manage_system.repository.UserRepository;
import com.korit.student_manage_system.repository.UserRoleRepository;
import com.korit.student_manage_system.security.jwt.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final JwtUtils jwtUtils;

    public ApiRespDto<?> addUserAdmin(SignupAdminReqDto signupAdminReqDto) {
        System.out.println("AuthService : addUserAdmin");
        Optional<User> foundUser = userRepository.findByUsername(signupAdminReqDto.getUsername());
        if (foundUser.isPresent()) {
            System.out.println("addUserAdmin : 중복된 이름");
            return new ApiRespDto<>("failed", "중복된 이름이 존재합니다.",signupAdminReqDto.getUsername());
        }
        Optional<User> user = userRepository.addUser(signupAdminReqDto.toEntity(bCryptPasswordEncoder));
        if (user.isEmpty()) {
            System.out.println("addUserAdmin : SQL user_tb 추가 실패");
            return new ApiRespDto<>("failed", "가입이 실패하였습니다.",signupAdminReqDto.getUsername());
        }

        UserRole userRole = UserRole.builder()
                .userId(user.get().getUserId())
                .roleId(1)
                .build();
        int result = userRoleRepository.addUserRole(userRole);
        if (result != 1) {
            System.out.println("addUserAdmin : SQL user_role_tb 추가 실패");
            return new ApiRespDto<>("failed", "가입이 실패하였습니다.",signupAdminReqDto.getUsername());
        }

        return new ApiRespDto<>("success", "가입을 축하합니다. " + user.get().getUsername() + " 님", user.get());
    }

    public ApiRespDto<?> addUserStudent(SignupStudentReqDto signupStudentReqDto) {
        System.out.println("AuthService : addUserAdmin");
        Optional<User> foundUser = userRepository.findByUsername(signupStudentReqDto.getUsername());
        if (foundUser.isPresent()) {
            System.out.println("addUserAdmin : 중복된 이름");
            return new ApiRespDto<>("failed", "중복된 이름이 존재합니다.",signupStudentReqDto.getUsername());
        }
        Optional<User> user = userRepository.addUser(signupStudentReqDto.toEntity(bCryptPasswordEncoder));
        if (user.isEmpty()) {
            System.out.println("addUserAdmin : SQL user_tb 추가 실패");
            return new ApiRespDto<>("failed", "가입이 실패하였습니다.",signupStudentReqDto.getUsername());
        }

        UserRole userRole = UserRole.builder()
                .userId(user.get().getUserId())
                .roleId(1)
                .build();
        int result = userRoleRepository.addUserRole(userRole);
        if (result != 1) {
            System.out.println("addUserAdmin : SQL user_role_tb 추가 실패");
            return new ApiRespDto<>("failed", "가입이 실패하였습니다.",signupStudentReqDto.getUsername());
        }

        return new ApiRespDto<>("success", "가입을 축하합니다. " + user.get().getUsername() + " 님", user.get());
    }

    public ApiRespDto<?> getAllUserList() {
        System.out.println("AuthService : getAllUserList");
        return new ApiRespDto<>("success","전체 조회 결과",userRepository.findAll());
    }

    public ApiRespDto<?> signin(SigninReqDto signinReqDto) {
        System.out.println();
        Optional<User> foundUser = userRepository.findByUsername(signinReqDto.getUsername());

        if(foundUser.isEmpty()) {
            System.out.println("signin : username 없음");
            return new ApiRespDto<>("failed", "사용자 정보를 다시 확인하세요.",null);
        }

        System.out.println(bCryptPasswordEncoder.encode(signinReqDto.getPassword()));
        System.out.println(foundUser.get().getPassword());

        if(!bCryptPasswordEncoder.matches(signinReqDto.getPassword(),foundUser.get().getPassword())) {
            System.out.println("signin : password 불일치");
            return new ApiRespDto<>("failed", "사용자 정보를 다시 확인하세요.",null);
        }

        String token = jwtUtils.generateAccessToken(String.valueOf(foundUser.get().getUserId()));

        System.out.println(token);
        if (token.isBlank()) {
            System.out.println("signin : AccessToken 발행 실패");
            return new ApiRespDto<>("failed", "문제가 발생하였습니다.",null);
        }

        return new ApiRespDto<>("success", "로그인 되었습니다.", token);
    }
}