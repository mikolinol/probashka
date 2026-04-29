package com.example.proba.model;

import lombok.Data;

@Data
public class Student {
    private int id;
    private String firstname;
    private String lastname;
    private String patronymic;
    private int groupId;
    private Group group;
}
