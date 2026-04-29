package com.example.proba.dto.request;

import com.example.proba.model.Group;
import lombok.Data;

@Data
public class StudentRequest {
    private int id;
    private String firstname;
    private String lastname;
    private String patronymic;
    private GroupRequest group;
}
