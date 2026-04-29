package com.example.proba.controller;

import com.example.proba.dto.request.StudentRequest;
import com.example.proba.dto.response.StudentResponse;
import com.example.proba.mapper.StudentMapper;
import com.example.proba.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public List<StudentResponse> getAll() {
        return studentService.getAll()
                .stream()
                .map(StudentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public StudentResponse getById(@PathVariable int id) throws SQLException {
        return StudentMapper.toResponse(studentService.getById(id));
    }


    @GetMapping("/group/{groupId}")
    public List<StudentResponse> getByGroupId(@PathVariable int groupId) throws SQLException {
        return studentService.getByGroupId(groupId)

                .stream()
                .map(StudentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @PostMapping
    public void save(@RequestBody StudentRequest request) throws SQLException {
        studentService.save(StudentMapper.fromRequest(request));
    }


    @PutMapping("/{id}")
    public void update(@PathVariable int id, @RequestBody StudentRequest request) throws SQLException{
        request.setId(id);
        studentService.update(StudentMapper.fromRequest(request));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) throws SQLException{
        studentService.delete(id);
    }
}