package com.korit.student_manage_system.controller;

import com.korit.student_manage_system.dto.SigninReqDto;
import com.korit.student_manage_system.dto.SignupAdminReqDto;
import com.korit.student_manage_system.dto.SignupStudentReqDto;
import com.korit.student_manage_system.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/signup/admin")
    public ResponseEntity<?> signupAdmin(@RequestBody SignupAdminReqDto signupAdminReqDto) {
        return ResponseEntity.ok(authService.addUserAdmin(signupAdminReqDto));
    }

    @PostMapping("/signup/student")
    public ResponseEntity<?> signupStudent(@RequestBody SignupStudentReqDto signupStudentReqDto) {
        return ResponseEntity.ok(authService.addUserStudent(signupStudentReqDto));
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(authService.getAllUserList());
    }

    @PostMapping("/signin")
    public ResponseEntity<?> signin(@RequestBody SigninReqDto signinReqDto) {
        return ResponseEntity.ok(authService.signin(signinReqDto));
    }

}
