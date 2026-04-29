package com.example.proba.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.util.List;

@Data
public class Group {
    private int id;
    private String name;
    private int year;

    @JsonIgnore
    private List<Student> students;
}
