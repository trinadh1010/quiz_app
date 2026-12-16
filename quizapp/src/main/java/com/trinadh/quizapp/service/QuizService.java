package com.trinadh.quizapp.service;

import com.trinadh.quizapp.dao.Questiondao;
import com.trinadh.quizapp.dao.Quizdao;
import com.trinadh.quizapp.model.Question;
import com.trinadh.quizapp.model.QuestionWrapper;
import com.trinadh.quizapp.model.Quiz;

import com.trinadh.quizapp.model.ResponseWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    Quizdao quizdao;
    @Autowired
    Questiondao questiondao;
    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        List<Question> questions = questiondao.findRandomQuestionsByCategory(category,numQ);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizdao.save(quiz);

        return new ResponseEntity<>("quiz created", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuiz(Integer id) {
        Optional<Quiz> quiz = quizdao.findById(id);
        List<Question> question = quiz.get().getQuestions();

        List<QuestionWrapper> questionWrappers = new ArrayList<>();
        for(Question qw : question){
            QuestionWrapper q = new QuestionWrapper(qw.getId(),qw.getOption1(),qw.getOption2(), qw.getOption3(), qw.getOption4(), qw.getQuestionTitle());
            questionWrappers.add(q);
        }

        return new ResponseEntity<>(questionWrappers,HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<ResponseWrapper> responses) {
        Optional<Quiz> quiz = quizdao.findById(id);
        List<Question> questions = quiz.get().getQuestions();
        int i=0;
        int right=0;
        for(ResponseWrapper response: responses){
            if(response.getResponse().equals(questions.get(i).getRightAnswer())){
                right++;
            }
            i++;
        }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}
