package com.sanjay.question_service.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sanjay.question_service.model.Question;

public interface QuestionDao extends JpaRepository<Question, Integer>{

    List<Question> findByCategory(String category);

    @Query(value = "SELECT q.id FROM QUESTION q WHERE q.category =: category ORDER BY RANDOM() LIMIT :numQ",nativeQuery = true)
    List<Question> findRandomQuestionsByCategory(String category);

    List<Integer> findRandomQuestionsByCategory(String category, int numQ);
}
