package com.korit.student_manage_system.service;

import com.korit.student_manage_system.dto.ApiRespDto;
import com.korit.student_manage_system.dto.ChangePasswordReqDto;
import com.korit.student_manage_system.dto.RemoveStudentReqDto;
import com.korit.student_manage_system.dto.SignupAdminReqDto;
import com.korit.student_manage_system.entity.User;
import com.korit.student_manage_system.entity.UserRole;
import com.korit.student_manage_system.repository.UserRepository;
import com.korit.student_manage_system.security.model.Principal;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AccountService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public ApiRespDto<?> getAllUserList() {
        System.out.println("AccountService : getAllUserList");
        return new ApiRespDto<>("success", "전체 조회 성공",userRepository.findAll());
    }



    public ApiRespDto<?> updatePassword(ChangePasswordReqDto changePasswordReqDto,Principal principal) {
        System.out.println("AccountService : updatePassword");
        if (principal == null) {
            System.out.println("updatePassword : 잘못된 접근");
            return new ApiRespDto<>("failed", "잘못된 접근 입니다.",null);
        }

        if(!bCryptPasswordEncoder.matches(changePasswordReqDto.getOldPassword(), principal.getPassword())) {
            System.out.println("updatePassword : oldPassword 오류");
            return new ApiRespDto<>("failed", "사용자 정보를 다시 확인 하세요.",null);
        }

        if(changePasswordReqDto.getNewPassword().equals(changePasswordReqDto.getOldPassword())) {
            System.out.println("updatePassword : newPassword 오류");
            return new ApiRespDto<>("failed", "입력 정보를 다시 확인하세요.",null);
        }

        User user = changePasswordReqDto.toEntity(bCryptPasswordEncoder);
        user.setUsername(principal.getUsername());
        user.setUserId(principal.getUserId());

        System.out.println(user.getUserId());
        System.out.println(user.getUsername());

        int result = userRepository.updatePassword(user);

        if(result != 1) {
            System.out.println("updatePassword : 업데이트 실패");
            return new ApiRespDto<>("failed", "수정에 실패하였습니다.",null);
        }

        return new ApiRespDto<>("success", "패스워드 변경에 성공하였습니다.",null);
    }

    public ApiRespDto<?> removeStudent(RemoveStudentReqDto removeStudentReqDto,Principal principal) {
        System.out.println("AccountService : removeStudent");
        System.out.println(principal);
        if (principal == null) {
            System.out.println("removeStudent : 잘못된 접근");
            return new ApiRespDto<>("failed", "잘못된 접근 입니다.",null);
        }

        if (principal.getUserRoleList().stream().noneMatch(userRole -> userRole.getRoleId() == 1) ||
        !principal.getUsername().equals(removeStudentReqDto.getUsername())) {
            System.out.println("removeStudent : 권한 오류");
            return new ApiRespDto<>("failed", "선생님이 아니거나 본인이 아닙니다.", principal.getUsername());
        }

        Optional<User> foundUser = userRepository.findByUsername(removeStudentReqDto.getUsername());

        if (foundUser.isEmpty()) {
            System.out.println("removeStudent : username 없음");
            return new ApiRespDto<>("failed", "해당하는 학생이 없습니다.", removeStudentReqDto.getUsername());
        }

        int result = userRepository.removeUser(foundUser.get().getUserId());

        if (result != 1) {
            System.out.println("removeStudent : 업데이트 실패");
            return new ApiRespDto<>("failed", "삭제에 실패하였습니다.",null);
        }

        return new ApiRespDto<>("success", "삭제에 성공하였습니다.", null);
    }
}
