package com.example.proba.service;

import com.example.proba.model.Student;
import com.example.proba.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
@Service
@RequiredArgsConstructor
public class StudentService {

    private final DataSource dataSource;
    private final StudentRepository studentRepository;

    public List<Student> getAll() {
        try (Connection connection = dataSource.getConnection()) {
            return studentRepository.findAll(connection);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Student getById(int id) {
        try (Connection connection = dataSource.getConnection()) {
            return studentRepository.findById(connection, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Student> getByGroupId(int groupId) {
        try (Connection connection = dataSource.getConnection()) {
            return studentRepository.findByGroupId(connection, groupId);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void save(Student student) {
        try (Connection connection = dataSource.getConnection()) {
            studentRepository.save(connection, student);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Student student) {
        try (Connection connection = dataSource.getConnection()) {
            studentRepository.update(connection, student);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(int id) {
        try (Connection connection = dataSource.getConnection()) {
            studentRepository.delete(connection, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}