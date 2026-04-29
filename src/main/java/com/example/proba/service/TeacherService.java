package com.example.proba.service;

import com.example.proba.model.Teacher;
import com.example.proba.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
@Service
@RequiredArgsConstructor
public class TeacherService {

    private final DataSource dataSource;
    
    private final TeacherRepository teacherRepository;

    public List<Teacher> getAll() {
        try (Connection connection = dataSource.getConnection()) {
            return teacherRepository.findAll(connection);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Teacher getById(int id) {
        try (Connection connection = dataSource.getConnection()) {
            return teacherRepository.findById(connection, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void save(Teacher teacher) {
        try (Connection connection = dataSource.getConnection()) {
            teacherRepository.save(connection, teacher);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Teacher teacher) {
        try (Connection connection = dataSource.getConnection()) {
            teacherRepository.update(connection, teacher);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(int id) {
        try (Connection connection = dataSource.getConnection()) {
            teacherRepository.delete(connection, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}