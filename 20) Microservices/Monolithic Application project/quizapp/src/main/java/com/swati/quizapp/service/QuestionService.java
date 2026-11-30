package com.swati.quizapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.swati.quizapp.dao.QuestionDao;
import com.swati.quizapp.model.Question;

@Service 
public class QuestionService {

    @Autowired 
    QuestionDao questionDao;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try{
            return new ResponseEntity<>(questionDao.findAll(),HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
        }

        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }


    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try{
             return new ResponseEntity<>(questionDao.findByCategory(category),HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
        }
        
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        try{
            questionDao.save(question);
            return new ResponseEntity<>("success",HttpStatus.CREATED);
        }catch(Exception e){
            e.printStackTrace();
        }
        
       return new ResponseEntity<>("failed", HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> updateQuestion(int id,Question updatedQuestion) {
        try{
            if (questionDao.existsById(id)){
                updatedQuestion.setId(id);
                questionDao.save(updatedQuestion);
                return new ResponseEntity<>("Question " + id + " updated successfully",HttpStatus.OK);
            }
            return new ResponseEntity<>("Question " + id + " not found",HttpStatus.NOT_FOUND);
            
        }catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("failed to update question " + id, HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> deleteQuestion(int id) {
        try{
            questionDao.deleteById(id);
            return new ResponseEntity<>("Question " + id + " deleted successfully",HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
        }

        return new ResponseEntity<>("Question " + id + " not found", HttpStatus.BAD_REQUEST);
    }
    
}