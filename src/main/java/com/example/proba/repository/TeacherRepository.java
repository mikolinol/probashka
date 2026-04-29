package com.example.proba.repository;

import com.example.proba.mapper.TeacherMapper;
import com.example.proba.model.Teacher;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
@Repository
public class TeacherRepository {

    public List<Teacher> findAll(Connection connection) throws SQLException {
        List<Teacher> list = new ArrayList<>();
        String sql = "SELECT * FROM teachers";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(TeacherMapper.mapDB(rs));
            }
        }
        return list;
    }

    public Teacher findById(Connection connection, int id) throws SQLException {
        String sql = "SELECT * FROM teachers WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return TeacherMapper.mapDB(rs);
                }
            }
        }
        return null;
    }

    public void save(Connection connection, Teacher teacher) throws SQLException {
        String sql = "INSERT INTO teachers (firstname, lastname, patronymic) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, teacher.getFirstname());
            ps.setString(2, teacher.getLastname());
            ps.setString(3, teacher.getPatronymic());
            ps.executeUpdate();
        }
    }

    public void update(Connection connection, Teacher teacher) throws SQLException {
        String sql = "UPDATE teachers SET firstname = ?, lastname = ?, patronymic = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, teacher.getFirstname());
            ps.setString(2, teacher.getLastname());
            ps.setString(3, teacher.getPatronymic());
            ps.setInt(4, teacher.getId());
            ps.executeUpdate();
        }
    }

    public void delete(Connection connection, int id) throws SQLException {
        String sql = "DELETE FROM teachers WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}