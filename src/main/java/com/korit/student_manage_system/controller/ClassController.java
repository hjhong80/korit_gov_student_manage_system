package com.korit.student_manage_system.controller;

import com.korit.student_manage_system.dto.AddClassReqDto;
import com.korit.student_manage_system.dto.RemoveClassReqDto;
import com.korit.student_manage_system.mapper.ClassMapper;
import com.korit.student_manage_system.security.model.Principal;
import com.korit.student_manage_system.service.ClassService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/class")
@RequiredArgsConstructor
public class ClassController {
    private final ClassService classService;

    @PostMapping("/add")
    public ResponseEntity<?> addClass(@RequestBody AddClassReqDto addClassReqDto, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(classService.addClass(addClassReqDto,principal));
    }

    @PostMapping("/remove")
    public ResponseEntity<?> removeClass(@RequestBody RemoveClassReqDto removeClassReqDto,@AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(classService.removeClass(removeClassReqDto,principal));
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllClassList(@AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(classService.getAllClassList(principal));
    }



}
