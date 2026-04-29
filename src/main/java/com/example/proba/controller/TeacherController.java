package com.example.proba.controller;

import com.example.proba.dto.request.TeacherRequest;
import com.example.proba.dto.response.TeacherResponse;
import com.example.proba.mapper.TeacherMapper;
import com.example.proba.model.Teacher;
import com.example.proba.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {



    private final TeacherService teacherService;

    @GetMapping
    public List<TeacherResponse> getAll() throws SQLException{
        return teacherService.getAll()
                .stream()
                .map(TeacherMapper::toResponse)
                .collect(Collectors.toList());
    }



    @GetMapping("/{id}")
    public TeacherResponse getById(@PathVariable int id){
        return TeacherMapper.toResponse(teacherService.getById(id));
    }


    @PostMapping
    public void save(@RequestBody TeacherRequest request) {
        teacherService.save(TeacherMapper.fromRequest(request));
    }

    @PutMapping("/{id}")
    public void update(@PathVariable int id,@RequestBody TeacherRequest request) throws SQLException{
        request.setId(id);
        teacherService.update(TeacherMapper.fromRequest(request));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) throws SQLException{
        teacherService.delete(id);
    }
}
