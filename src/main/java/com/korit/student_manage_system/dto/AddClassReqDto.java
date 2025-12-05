package com.korit.student_manage_system.dto;

import com.korit.student_manage_system.entity.Class;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddClassReqDto {
    private String classname;
    private String classDescription;

    public Class toEntity() {
        return Class.builder()
                .classname(classname)
                .classDescription(classDescription)
                .build();
    }
}
