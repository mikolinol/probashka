package com.example.proba.mapper;

import com.example.proba.dto.request.AssignmentRequest;
import com.example.proba.dto.response.AssignmentResponse;
import com.example.proba.enums.AssignmentStatus;
import com.example.proba.model.Assignment;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public final class AssignmentMapper {

    public static Assignment mapDB(ResultSet rs) throws SQLException {
        Assignment entity = new Assignment();
        entity.setId(rs.getInt("id"));
        entity.setName(rs.getString("name"));
        entity.setStatus(AssignmentStatus.getByID(rs.getInt("status")));

        Timestamp timestamp = rs.getTimestamp("deadline");
        entity.setDeadline(timestamp != null ? timestamp.toLocalDateTime() : null);

        entity.setDescription(rs.getString("description"));
        entity.setGrade((Double) rs.getObject("grade"));
        return entity;
    }



    public static Assignment fromRequest(AssignmentRequest payload) {
        Assignment entity = new Assignment();
        entity.setId(payload.getId());
        entity.setName(payload.getName());
        entity.setDescription(payload.getDescription());
        entity.setGrade(payload.getGrade());
        entity.setStatus(AssignmentStatus.getByID(payload.getStatus()));
        entity.setDeadline(payload.getDeadline());
        return entity;
    }


    public static AssignmentResponse toResponse(Assignment entity){
        AssignmentResponse payload = new AssignmentResponse();
        payload.setId(entity.getId());
        payload.setName(entity.getName());
        payload.setDescription(entity.getDescription());
        payload.setGrade(entity.getGrade());
        payload.setStatus(entity.getStatus().getId());
        payload.setDeadline(entity.getDeadline());
        return payload;
    }
}
