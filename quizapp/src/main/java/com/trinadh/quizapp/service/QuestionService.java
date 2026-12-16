package com.trinadh.quizapp.service;

import com.trinadh.quizapp.model.Question;
import com.trinadh.quizapp.dao.Questiondao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    Questiondao questiondao;

    public ResponseEntity<List<Question>> getAllQuestions() {
        return new ResponseEntity<>(questiondao.findAll(),HttpStatus.OK);
    }

    public List<Question> getQuestionsByCategory(String category) {
        return questiondao.findByCategory(category);
    }

    public ResponseEntity<String> addQuestions(Question question) {
        questiondao.save(question);
        return new ResponseEntity<>("success",HttpStatus.CREATED);
    }
}
