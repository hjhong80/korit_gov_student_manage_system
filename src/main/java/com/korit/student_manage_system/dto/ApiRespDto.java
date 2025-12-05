package com.korit.student_manage_system.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@AllArgsConstructor
public class ApiRespDto<T> {
    private String status;
    private String message;
    private T body;
}