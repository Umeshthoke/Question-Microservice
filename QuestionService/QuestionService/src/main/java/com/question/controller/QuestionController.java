package com.question.controller;

import com.question.entity.Question;
import com.question.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;


    @PostMapping
    Question CreateQuestion(@RequestBody Question question){

         return questionService.create(question);
    }

    @GetMapping
    List<Question> getAll(){

        return questionService.get();
    }

    @GetMapping("/{id}")

    Question getOne(@PathVariable long id){

          return questionService.getOne(id);
    }

    //Get all question of specific Quiz
    @GetMapping("/quiz/{quizId}")

    public List<Question>getQuestionsOfQuiz(@PathVariable Long quizId){

            return questionService.getQuestionsOfQuiz(quizId);
    }
}
