package com.example.proba.model;

import com.example.proba.enums.AssignmentStatus;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Assignment {
    private int id;
    private String name;
    private LocalDateTime deadline;
    private Double grade;
    private AssignmentStatus status;
    private String description;
}
