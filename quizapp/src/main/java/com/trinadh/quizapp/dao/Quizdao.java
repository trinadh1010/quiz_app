package com.trinadh.quizapp.dao;

import com.trinadh.quizapp.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Quizdao extends JpaRepository<Quiz,Integer> {

}
