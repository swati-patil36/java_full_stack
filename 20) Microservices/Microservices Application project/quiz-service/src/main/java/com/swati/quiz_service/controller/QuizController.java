package com.swati.quiz_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.swati.quiz_service.model.QuestionWrapper;
import com.swati.quiz_service.model.QuizDto;
import com.swati.quiz_service.model.Response;
import com.swati.quiz_service.service.QuizService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

@RestController 
@RequestMapping("quiz")
public class QuizController {

    @Autowired 
    QuizService quizService;

    @PostMapping("create") //http://localhost:8080/quiz/create?category=java&numQ=5&title=JQuiz2
    public ResponseEntity<String> createQuiz(@RequestBody QuizDto quizdto){
        return quizService.createQuiz(quizdto.getCategoryName(),quizdto.getNumQuestions(),quizdto.getTitle());
    }

    @GetMapping ("get/{id}") //http://localhost:8080/quiz/get/1
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable int id){
        return quizService.getQuizQuestions(id);
    }

    @PostMapping ("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable int id, @RequestBody List<Response> responces){
        return quizService.calculateResult(id, responces);
    }
    
}
