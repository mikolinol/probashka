package com.example.proba.mapper;


import com.example.proba.dto.request.TeacherRequest;
import com.example.proba.dto.response.TeacherResponse;
import com.example.proba.model.Teacher;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import java.sql.ResultSet;
import java.sql.SQLException;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public final class TeacherMapper {


    public  static Teacher mapDB(ResultSet rs) throws SQLException {
        Teacher entity = new Teacher();
        entity.setId(rs.getInt("id"));
        entity.setFirstname(rs.getString("firstname"));
        entity.setLastname(rs.getString("lastname"));
        entity.setPatronymic(rs.getString("patronymic"));
        return entity;

    }


    public static Teacher fromRequest(TeacherRequest payload){
        Teacher entity =new Teacher();
        entity.setId(payload.getId());
        entity.setFirstname(payload.getFirstname());
        entity.setLastname(payload.getLastname());
        entity.setPatronymic(payload.getPatronymic());
        return entity;
    }

    public static TeacherResponse toResponse(Teacher entity){
        TeacherResponse payload =new TeacherResponse();
        payload.setId(entity.getId());
        payload.setFirstname(entity.getFirstname());
        payload.setLastname(entity.getLastname());
        payload.setPatronymic(entity.getPatronymic());
        return payload;
    }
}
