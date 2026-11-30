package com.swati.quizapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.swati.quizapp.model.Question;
import com.swati.quizapp.model.QuestionWrapper;
import com.swati.quizapp.model.Response;
import com.swati.quizapp.service.QuizService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

@RestController 
@RequestMapping("quiz")
public class QuizController {

    @Autowired 
    QuizService quizService;

    @PostMapping("create") //http://localhost:8080/quiz/create?category=java&numQ=5&title=JQuiz2
    public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam int numQ, @RequestParam String title){
        return quizService.createQuiz(category, numQ, title);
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
