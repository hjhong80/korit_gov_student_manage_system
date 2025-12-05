package com.korit.student_manage_system.service;

import com.korit.student_manage_system.dto.AddClassReqDto;
import com.korit.student_manage_system.dto.AddStudentClassReqDto;
import com.korit.student_manage_system.dto.ApiRespDto;
import com.korit.student_manage_system.dto.RemoveClassReqDto;
import com.korit.student_manage_system.entity.Class;
import com.korit.student_manage_system.entity.StudentClass;
import com.korit.student_manage_system.repository.ClassRepository;
import com.korit.student_manage_system.repository.StudentClassRepository;
import com.korit.student_manage_system.security.model.Principal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClassService {
    private final ClassRepository classRepository;
    private final StudentClassRepository studentClassRepository;

    public ApiRespDto<?> addClass(AddClassReqDto addClassReqDto, Principal principal) {
        System.out.println("ClassService : addClass");
        if (principal == null) {
            System.out.println("addClass : 잘못된 접근");
            return new ApiRespDto<>("failed", "잘못된 접근 입니다.", null);
        }

        if (isStudent(principal)) {
            System.out.println("addClass : 권한 오류");
            return new ApiRespDto<>("failed", "당신은 선생님이 아닙니다.", principal.getUsername());
        }

        Optional<Class> foundClass = classRepository.findByClassname(addClassReqDto.getClassname());
        if (foundClass.isPresent()) {
            System.out.println("addClass : 이름 중복");
            return new ApiRespDto<>("failed", "classname이 중복되었습니다.", addClassReqDto.getClassname());
        }

        int result = classRepository.addClass(addClassReqDto.toEntity());
        if (result != 1) {
            System.out.println("addClass : 추가 실패");
            return new ApiRespDto<>("failed", "class 추가에 실패하였습니다.", addClassReqDto);
        }

        return new ApiRespDto<>("success", "class 추가에 성공하였습니다.", addClassReqDto);
    }

    public ApiRespDto<?> getAllClassList(Principal principal) {
        System.out.println("classRepository : getAllClassList");
        if (isStudent(principal)) {
            System.out.println("addClass : 권한 오류");
            return new ApiRespDto<>("failed", "당신은 선생님이 아닙니다.", principal.getUsername());
        }

        return new ApiRespDto<>("success", "전체 조회 완료",classRepository.findAll());
    }

    public ApiRespDto<?> removeClass(RemoveClassReqDto removeClassReqDto, Principal principal) {
        System.out.println("classRepository : removeClass");
        System.out.println(removeClassReqDto);
        System.out.println(removeClassReqDto.getClassname());
        if (isStudent(principal)) {
            System.out.println("removeClass : 권한 오류");
            return new ApiRespDto<>("failed", "당신은 선생님이 아닙니다.", principal.getUsername());
        }
        Optional<Class> foundClass = classRepository.findByClassname(removeClassReqDto.getClassname());

        if(foundClass.isEmpty()) {
            System.out.println("removeClass : class 없음");
            return new ApiRespDto<>("failed", "해당하는 이름의 class가 없습니다.", removeClassReqDto);
        }

        int result = classRepository.removeClass(foundClass.get().getClassId());

        if (result != 1) {
            System.out.println("removeClassClass : 삭제 실패");
            return new ApiRespDto<>("failed", "class 삭제에 실패하였습니다.", removeClassReqDto);
        }

        return new ApiRespDto<>("success", "class 삭제에 성공하였습니다.",removeClassReqDto);
    }

    public ApiRespDto<?> getAllStudentClass(Principal principal) {
        System.out.println("ClassService : getAllStudentClass");
        if(!isStudent(principal)) {
            System.out.println("getAllStudentClass : 학생이 아님");
            return new ApiRespDto<>("failed", "당신은 학생이 아닙니다.", principal.getUsername());
        }

        return new ApiRespDto<>("success", "조회에 성공하였습니다.",studentClassRepository.findByUserId(principal.getUserId()));
    }

    public ApiRespDto<?> joinClass(AddStudentClassReqDto addStudentClassReqDto,Principal principal) {
        System.out.println("ClassService : joinClass");
        if(!isStudent(principal)) {
            System.out.println("getAllStudentClass : 학생이 아님");
            return new ApiRespDto<>("failed", "당신은 학생이 아닙니다.", principal.getUsername());
        }

        Optional<Class> foundClass = classRepository.findByClassname(addStudentClassReqDto.getClassname());
        if(foundClass.isEmpty()) {
            System.out.println("getAllStudentClass : classname 없음");
            return new ApiRespDto<>("failed", "classname을 찾을 수 없습니다.", principal.getUsername());
        }

        List<StudentClass> foundStudentClassList = studentClassRepository.findByUserId(principal.getUserId());

        if (foundStudentClassList.stream()
                .anyMatch(studentClass ->
                        studentClass.get_class()
                                .getClassname()
                                .equals(addStudentClassReqDto.getClassname()))) {
            System.out.println("getAllStudentClass : 이미 수강중임");
            return new ApiRespDto<>("failed", "이미 수강중입니다.", foundStudentClassList);
        }

        StudentClass studentClass = StudentClass.builder()
                .userId(principal.getUserId())
                .classId(foundClass.get().getClassId())
                .build();
        int result = studentClassRepository.addClass(studentClass);
        if(result != 1) {
            System.out.println("getAllStudentClass : 추가 실패");
            return new ApiRespDto<>("failed", "수강에 실패하였습니다.", addStudentClassReqDto.getClassname());
        }

        return new ApiRespDto<>("success", "수강에 성공하였습니다.", addStudentClassReqDto.getClassname());
    }

    public

    public boolean isStudent(Principal principal) {
        if (principal.getUserRoleList().stream().noneMatch(userRole -> userRole.getRoleId() == 1)) {
            System.out.println("isStudent : principal은 학생임");
            return true;
        }
        System.out.println("isStudent : principal은 선생임");
        return false;
    }

}
