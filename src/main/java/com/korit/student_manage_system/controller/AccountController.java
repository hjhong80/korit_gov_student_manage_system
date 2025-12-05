package com.korit.student_manage_system.controller;

import com.korit.student_manage_system.dto.ChangePasswordReqDto;
import com.korit.student_manage_system.dto.RemoveStudentReqDto;
import com.korit.student_manage_system.repository.UserRepository;
import com.korit.student_manage_system.security.model.Principal;
import com.korit.student_manage_system.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @GetMapping("/all")
    public ResponseEntity<?> getAllUserList() {
        return ResponseEntity.ok(accountService.getAllUserList());
    }

    @PostMapping("/password")
    public ResponseEntity<?> changePassword(@RequestBody ChangePasswordReqDto changePasswordReqDto, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(accountService.updatePassword(changePasswordReqDto,principal));
    }

    @PostMapping("/remove")
    public ResponseEntity<?> removeStudent(@RequestBody RemoveStudentReqDto removeStudentReqDto,@AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(accountService.removeStudent(removeStudentReqDto, principal));
    }

}
