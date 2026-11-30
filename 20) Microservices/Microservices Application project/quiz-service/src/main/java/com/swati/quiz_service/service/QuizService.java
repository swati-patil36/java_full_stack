package com.swati.quiz_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

// import com.swati.quiz_service.dao.QuestionDao;
import com.swati.quiz_service.dao.QuizDao;
import com.swati.quiz_service.feign.QuizInterface;
import com.swati.quiz_service.model.QuestionWrapper;
import com.swati.quiz_service.model.Quiz;
import com.swati.quiz_service.model.Response;

import java.util.ArrayList;

@Service 
public class QuizService {

    @Autowired 
    QuizDao quizDao;
    
    // @Autowired
    // QuestionDao questionDao;

    @Autowired 
    QuizInterface quizInterface;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        //Call the generate url - RestTemplate http://localhost:8080/question/generate

        List<Integer> questions = quizInterface.getQuestionsForQuiz(category, numQ).getBody();
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
        quizDao.save(quiz);
        
        return new ResponseEntity<>("Success",HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(int id) {
        Quiz quiz = quizDao.findById(id).get();
        List<Integer> questionIds = quiz.getQuestionIds();
        quizInterface.getQuestionsFromId(questionIds);
        ResponseEntity<List<QuestionWrapper>> questionsForUser = quizInterface.getQuestionsFromId(questionIds);

        return questionsForUser;
    }

    public ResponseEntity<Integer> calculateResult(int id, List<Response> responces) {
        ResponseEntity<Integer>score = quizInterface.getScore(responces);
        return score;
    }
            

    
}
