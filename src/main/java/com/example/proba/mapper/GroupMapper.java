package com.example.proba.mapper;


import com.example.proba.dto.request.GroupRequest;
import com.example.proba.dto.response.GroupResponse;
import com.example.proba.model.Group;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import java.sql.ResultSet;
import java.sql.SQLException;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public final class GroupMapper{
    public static Group mapDB(ResultSet rs) throws SQLException {
        Group entity=new Group();
        entity.setId(rs.getInt("id"));
        entity.setName(rs.getString("name"));
        entity.setYear(rs.getInt("year"));
        return entity;
    }


    public static Group fromRequest(GroupRequest payload){
        Group entity = new Group();
        entity.setId(payload.getId());
        entity.setName(payload.getName());
        entity.setYear(payload.getYear());
        return entity;

    }


    public static GroupResponse toResponse(Group entity){
        GroupResponse payload =new GroupResponse();
        payload.setId(entity.getId());
        payload.setName(entity.getName());
        payload.setYear(entity.getYear());
        return payload;
    }
}
