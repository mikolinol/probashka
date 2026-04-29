package com.example.proba.mapper;

import com.example.proba.dto.request.StudentRequest;
import com.example.proba.dto.response.StudentResponse;
import com.example.proba.model.Student;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import java.sql.ResultSet;
import java.sql.SQLException;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public final class StudentMapper {

    public static Student studentDB(ResultSet rs) throws SQLException {
        Student entity = new Student();
        entity.setId(rs.getInt("id"));
        entity.setFirstname(rs.getString("firstname"));
        entity.setLastname(rs.getString("lastname"));
        entity.setPatronymic(rs.getString("patronymic"));
        entity.setGroupId(rs.getInt("group_id"));
        return entity;
    }


    public static Student fromRequest(StudentRequest payload) {
        Student entity = new Student();
        entity.setId(payload.getId());
        entity.setFirstname(payload.getFirstname());
        entity.setLastname(payload.getLastname());
        entity.setPatronymic(payload.getPatronymic());
        entity.setGroup(GroupMapper.fromRequest(payload.getGroup()));
        return entity;

    }

    public static StudentResponse toResponse(Student entity) {
        StudentResponse payload = new StudentResponse();
        payload.setId(entity.getId());
        payload.setFirstname(entity.getFirstname());
        payload.setLastname(entity.getLastname());
        payload.setPatronymic(entity.getPatronymic());
        if (entity.getGroup() != null) {
            payload.setGroup(GroupMapper.toResponse(entity.getGroup()));
        }
        return payload;
    }
}
