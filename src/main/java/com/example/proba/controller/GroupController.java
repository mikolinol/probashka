package com.example.proba.controller;

import com.example.proba.dto.request.GroupRequest;
import com.example.proba.dto.response.GroupResponse;
import com.example.proba.mapper.GroupMapper;
import com.example.proba.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
public class GroupController {
    private final GroupService groupService;


    @GetMapping
    public List<GroupResponse> getAll() throws SQLException{
        return groupService.getAll()
                .stream()
                .map(GroupMapper::toResponse)
                .collect(Collectors.toList());
    }


    @GetMapping("/{id}")
    public GroupResponse getById(@PathVariable int id) throws SQLException{
        return GroupMapper.toResponse(groupService.getById(id));
    }

    @PostMapping
    public void save(@RequestBody GroupRequest request) throws SQLException{
        groupService.save(GroupMapper.fromRequest(request));
    }

    @PutMapping("/{id}")
    public void update(@PathVariable int id,@RequestBody GroupRequest request) throws SQLException{
        request.setId(id);
        groupService.update(GroupMapper.fromRequest(request));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) throws SQLException{
        groupService.delete(id);
    }

}
