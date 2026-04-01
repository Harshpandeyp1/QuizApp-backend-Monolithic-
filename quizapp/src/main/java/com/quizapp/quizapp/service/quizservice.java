package com.quizapp.quizapp.service;


import com.quizapp.quizapp.Question;
import com.quizapp.quizapp.Questionwrapper;
import com.quizapp.quizapp.Response;
import com.quizapp.quizapp.dao.QuestionDao;
import com.quizapp.quizapp.dao.quizdao;
import com.quizapp.quizapp.quiz;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class quizservice {

    @Autowired
    quizdao quizdao;

    @Autowired
    QuestionDao questionDao;


    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        List<Question> questions = questionDao.findRandomQuestionByCategory(category, numQ);
        quiz quiz=new quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizdao.save(quiz);

        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<Questionwrapper>>getQuizquestion(Integer id) {
       Optional<quiz> quiz=quizdao.findById(id);
       List<Question>QuestionFromDb=quiz.get().getQuestions();
       List<Questionwrapper>questionForUser=new ArrayList<>();
       for(Question q:QuestionFromDb){
           Questionwrapper qw=new Questionwrapper(q.getId(),q.getQuestiontitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
           questionForUser.add(qw);
       }
       return new ResponseEntity<>(questionForUser,HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        quiz quiz=quizdao.findById(id).get(id);
        List<Question> questions=quiz.getQuestions();
        int right=0;
        int i=0;
        for(Response response:responses){
            if(response.getResponse().equals(questions.get(i).getRightanswer()))
                right++;
            i++;
        }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}
