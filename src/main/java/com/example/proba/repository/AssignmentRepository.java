package com.example.proba.repository;

import com.example.proba.mapper.AssignmentMapper;
import com.example.proba.model.Assignment;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import java.sql.*;


@Repository
public class AssignmentRepository {

    public List<Assignment> findAll(Connection connection) throws SQLException {
        List<Assignment> list = new ArrayList<>();
        String sql = "SELECT * FROM assignments";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(AssignmentMapper.mapDB(rs));
            }
        }
        return list;
    }

    public Assignment findById(Connection connection, int id) throws SQLException {
        String sql = "SELECT * FROM assignments WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return AssignmentMapper.mapDB(rs);
                }
            }
        }
        return null;
    }

    public void save(Connection connection, Assignment assignment) throws SQLException {
        String sql = "INSERT INTO assignments (name, description, grade, status, deadline) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, assignment.getName());
            ps.setString(2, assignment.getDescription());
            ps.setObject(3, assignment.getGrade());
            ps.setInt(4, assignment.getStatus().getId());
            if (assignment.getDeadline() != null) {
                ps.setTimestamp(5, Timestamp.valueOf(assignment.getDeadline()));
            } else {
                ps.setNull(5, java.sql.Types.TIMESTAMP);
            }
            ps.executeUpdate();
        }
    }

    public void update(Connection connection, Assignment assignment) throws SQLException {
        String sql = "UPDATE assignments SET name = ?, description = ?, grade = ?, status = ?, deadline = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, assignment.getName());
            ps.setString(2, assignment.getDescription());
            ps.setObject(3, assignment.getGrade());
            ps.setInt(4, assignment.getStatus().getId());
            if (assignment.getDeadline() != null) {
                ps.setTimestamp(5, Timestamp.valueOf(assignment.getDeadline()));
            } else {
                ps.setNull(5, java.sql.Types.TIMESTAMP);
            }
            ps.setInt(6, assignment.getId());
            ps.executeUpdate();
        }
    }

    public void delete(Connection connection, int id) throws SQLException {
        String sql = "DELETE FROM assignments WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}