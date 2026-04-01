package com.quizapp.quizapp;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;
    @ManyToMany
    private List<Question> questions;
}
