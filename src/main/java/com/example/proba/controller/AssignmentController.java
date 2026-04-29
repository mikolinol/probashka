package com.example.proba.controller;

import com.example.proba.dto.request.AssignmentRequest;
import com.example.proba.dto.response.AssignmentResponse;
import com.example.proba.mapper.AssignmentMapper;
import com.example.proba.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    @GetMapping
    public List<AssignmentResponse> getAll() {
        return assignmentService.getAll()
                .stream()
                .map(AssignmentMapper::toResponse)
                .collect(Collectors.toList());
    }


    @GetMapping("/{id}")
    public AssignmentResponse getById(@PathVariable int id) {
        return AssignmentMapper.toResponse(assignmentService.getById(id));
    }


    @PostMapping
    public void save(@RequestBody AssignmentRequest request) throws SQLException{
        assignmentService.save(AssignmentMapper.fromRequest(request));
    }

    @PutMapping("/{id}")
    public void update(@PathVariable int id,@RequestBody AssignmentRequest request) throws SQLException{
        request.setId(id);
        assignmentService.update(AssignmentMapper.fromRequest(request));
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) throws SQLException{
        assignmentService.delete(id);
    }





}
