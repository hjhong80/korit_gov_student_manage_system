package com.korit.student_manage_system.mapper;

import org.apache.ibatis.annotations.Mapper;
import com.korit.student_manage_system.entity.Class;

import java.util.List;
import java.util.Optional;

@Mapper
public interface ClassMapper {
    int addClass(Class _class);
    List<Class> findAll();
    Optional<Class> findById(int classId);
    Optional<Class> findByClassname(String classname);
    int removeClass(int classId);
}
