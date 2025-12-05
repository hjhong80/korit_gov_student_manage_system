package com.korit.student_manage_system.repository;

import com.korit.student_manage_system.mapper.ClassMapper;
import com.korit.student_manage_system.entity.Class;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ClassRepository {
    public final ClassMapper classMapper;

    public int addClass(Class _class) {
        return classMapper.addClass(_class);
    }

    public List<Class> findAll() {
        return classMapper.findAll();
    }

    public Optional<Class> findById(int classId) {
        return classMapper.findById(classId);
    }

    public Optional<Class> findByClassname(String classname) {
        return classMapper.findByClassname(classname);
    }

    public int removeClass(int classId) {
        return classMapper.removeClass(classId);
    }
}
