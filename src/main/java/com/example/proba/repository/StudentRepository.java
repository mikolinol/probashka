package com.example.proba.repository;

import com.example.proba.mapper.GroupMapper;
import com.example.proba.mapper.StudentMapper;
import com.example.proba.model.Group;
import com.example.proba.model.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class StudentRepository {

    private final GroupRepository groupRepository;

    public List<Student> findAll(Connection connection) throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students;";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Student student = StudentMapper.studentDB(rs);
                Group group = groupRepository.findById(connection, student.getGroupId());
                student.setGroup(group);
                list.add(student);
            }
        }
        return list;
    }

    public Student findById(Connection connection, int id) throws SQLException {
        String sql = "SELECT s.*, g.id as gid, g.name as gname, g.year as gyear " +
                "FROM students s JOIN student_groups g ON s.group_id = g.id " +
                "WHERE s.id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return StudentMapper.studentDB(rs);
                }
            }
        }
        return null;
    }

    public List<Student> findByGroupId(Connection connection, int groupId) throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT s.*, g.id as gid, g.name as gname, g.year as gyear " +
                "FROM students s JOIN student_groups g ON s.group_id = g.id " +
                "WHERE s.group_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, groupId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(StudentMapper.studentDB(rs));
                }
            }
        }
        return list;
    }

    public void save(Connection connection, Student student) throws SQLException {
        String sql = "INSERT INTO students (firstname, lastname, patronymic, group_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, student.getFirstname());
            ps.setString(2, student.getLastname());
            ps.setString(3, student.getPatronymic());
            ps.setInt(4, student.getGroup().getId());
            ps.executeUpdate();
        }
    }

    public void update(Connection connection, Student student) throws SQLException {
        String sql = "UPDATE students SET firstname = ?, lastname = ?, patronymic = ?, group_id = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, student.getFirstname());
            ps.setString(2, student.getLastname());
            ps.setString(3, student.getPatronymic());
            ps.setInt(4, student.getGroup().getId());
            ps.setInt(5, student.getId());
            ps.executeUpdate();
        }
    }

    public void delete(Connection connection, int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}