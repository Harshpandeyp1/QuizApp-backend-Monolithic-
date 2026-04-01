package com.quizapp.quizapp.controller;


import com.quizapp.quizapp.Question;
import com.quizapp.quizapp.Questionwrapper;
import com.quizapp.quizapp.Response;
import com.quizapp.quizapp.service.quizservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class quizcontroller
{
    @Autowired
    quizservice quizservice;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestParam String category,@RequestParam int numQ, @RequestParam String title){
           return quizservice.createQuiz(category,numQ,title);
    }
    @GetMapping("get/{id}")
    public ResponseEntity<List<Questionwrapper>> getQuizQuestions(@PathVariable Integer id){
        return quizservice.getQuizquestion(id);

    }
    @PostMapping("submit/{id}")
    public ResponseEntity<Integer >submitquiz(@PathVariable Integer id, @RequestBody List<Response> responses){
        return quizservice.calculateResult(id,responses);
    }
}
