package com.sanjay.question_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sanjay.question_service.service.QuestionService;
import com.sanjay.question_service.model.Question;
import com.sanjay.question_service.model.QuestionWrapper;
import com.sanjay.question_service.model.Response;

@RestController
@RequestMapping("question")
public class QuestionController {

        @Autowired
        QuestionService questionService;

        @GetMapping("allQuestions")
        public ResponseEntity<List<Question>> getAllQuestions() {
                return questionService.getAllQuestions();
        }

        @GetMapping("category/{category}")
        public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category) {
                return questionService.getQuestionByCategory(category);
        }

        @PostMapping("add")
        public ResponseEntity<String> addQuestion(@RequestBody Question question) {
                return questionService.addQuestion(question);
        }

        @DeleteMapping("remove/{id}")
        public String removeQuestion(@PathVariable int id) {
                return questionService.removeQuestionById(id);
        }

        @GetMapping("generate")
        public ResponseEntity<List<Integer>> getQuestionForQuiz(
                        @RequestParam String categoryName,
                        @RequestParam int numQuestions) {
                return questionService.getQuestionForQuiz(categoryName, numQuestions);
        }

        @PostMapping("getQuestions")
        public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds) {

                return questionService.getQuestionsFromId(questionIds);
        }

        @PostMapping("getScore")
        public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses){
                return questionService.getScore(responses);
        }

}
