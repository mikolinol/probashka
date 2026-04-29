package com.example.proba.dto.response;

import com.example.proba.model.Group;
import lombok.Data;

@Data
public class StudentResponse {
    private int id;
    private String firstname;
    private String lastname;
    private String patronymic;
    private GroupResponse group;
}
