package com.korit.student_manage_system.repository;

import com.korit.student_manage_system.entity.StudentClass;
import com.korit.student_manage_system.mapper.StudentClassMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class StudentClassRepository {
    private final StudentClassMapper studentClassMapper;

    public int addClass(StudentClass studentClass) {
        return studentClassMapper.addClass(studentClass);
    }

    public List<StudentClass> findByUserId(int userId) {
        return studentClassMapper.findByUserId(userId);
    }

    public int deleteClassByUserId(int userId) {
        return studentClassMapper.deleteClassByUserId(userId);
    }
}
