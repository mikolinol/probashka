package com.example.proba.dto.request;

import com.example.proba.enums.AssignmentStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AssignmentRequest {
    private int id;
    private String name;
    private LocalDateTime deadline;
    private Double grade;
    private int status;
    private String description;

}
