package com.quiz.contoller;


import com.quiz.entity.Quiz;
import com.quiz.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {


    @Autowired
    private QuizService quizService;


    @PostMapping
    public Quiz createQuiz(@RequestBody Quiz quiz){

             return quizService.add(quiz);
    }

    @GetMapping
    public List<Quiz>getAll(){

         return quizService.getAllQuiz();
    }

    @GetMapping("/{id}")

    public Quiz getById(@PathVariable long id){

        return quizService.getById(id);
    }


}
