package com.quizapp.quizapp.dao;

import com.quizapp.quizapp.quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface quizdao extends JpaRepository<quiz, Integer> {}
