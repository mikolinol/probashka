package com.example.proba.service;

import com.example.proba.model.Group;
import com.example.proba.repository.GroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.print.DocFlavor;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
@Service
@RequiredArgsConstructor
public class GroupService {

    private final DataSource dataSource;
    private final GroupRepository groupRepository;

    public List<Group> getAll() {
        try (Connection connection = dataSource.getConnection()) {
            return groupRepository.findAll(connection);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Group getById(int id) {
        try (Connection connection = dataSource.getConnection()) {
            return groupRepository.findById(connection, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void save(Group group) {
        try (Connection connection = dataSource.getConnection()) {
            groupRepository.save(connection, group);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Group group) {
        try (Connection connection = dataSource.getConnection()) {
            groupRepository.update(connection, group);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(int id) {
        try (Connection connection = dataSource.getConnection()) {
            groupRepository.delete(connection, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}