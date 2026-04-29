package com.example.proba.service;

import com.example.proba.model.Assignment;
import com.example.proba.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
@Service
@RequiredArgsConstructor
public class AssignmentService {

    private final DataSource dataSource;
    private final AssignmentRepository assignmentRepository;

    public List<Assignment> getAll() {
        try (Connection connection = dataSource.getConnection()) {
            return assignmentRepository.findAll(connection);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Assignment getById(int id) {
        try (Connection connection = dataSource.getConnection()) {
            return assignmentRepository.findById(connection, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void save(Assignment assignment) {
        try (Connection connection = dataSource.getConnection()) {
            assignmentRepository.save(connection, assignment);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Assignment assignment) {
        try (Connection connection = dataSource.getConnection()) {
            assignmentRepository.update(connection, assignment);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(int id) {
        try (Connection connection = dataSource.getConnection()) {
            assignmentRepository.delete(connection, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}