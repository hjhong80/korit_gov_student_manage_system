package com.korit.student_manage_system.mapper;

import com.korit.student_manage_system.entity.StudentClass;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StudentClassMapper {
    int addClass(StudentClass studentClass);
    List<StudentClass> findByUserId(int userId);
    int deleteClassByUserId(int userId);
}
