package com.example.proba.repository;

import com.example.proba.mapper.GroupMapper;
import com.example.proba.model.Group;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
@Repository
public class GroupRepository {

    public List<Group> findAll(Connection connection) throws SQLException {
        List<Group> list = new ArrayList<>();
        String sql = "SELECT * FROM student_groups";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(GroupMapper.mapDB(rs));
            }
        }
        return list;
    }

    public Group findById(Connection connection, int id) throws SQLException {
        String sql = "SELECT * FROM student_groups WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return GroupMapper.mapDB(rs);
                }
            }
        }
        return null;
    }

    public void save(Connection connection, Group group) throws SQLException {
        String sql = "INSERT INTO student_groups (name, year) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, group.getName());
            ps.setInt(2, group.getYear());
            ps.executeUpdate();
        }
    }

    public void update(Connection connection, Group group) throws SQLException {
        String sql = "UPDATE student_groups SET name = ?, year = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, group.getName());
            ps.setInt(2, group.getYear());
            ps.setInt(3, group.getId());
            ps.executeUpdate();
        }
    }

    public void delete(Connection connection, int id) throws SQLException {
        String sql = "DELETE FROM student_groups WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}