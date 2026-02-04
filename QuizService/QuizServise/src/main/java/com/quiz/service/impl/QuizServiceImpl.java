package com.quiz.service.impl;

import com.quiz.entity.Quiz;
import com.quiz.repositories.QuizRepo;
import com.quiz.service.QuestionClient;
import com.quiz.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizServiceImpl implements QuizService {

    @Autowired
    private QuizRepo quizRepo;
    @Autowired
    QuestionClient questionClient;

    @Override
    public Quiz add(Quiz quiz) {


        return quizRepo.save(quiz);
    }

    @Override
    public List<Quiz> getAllQuiz() {
        List<Quiz> quizzes= quizRepo.findAll();

      List<Quiz>newQuizList=  quizzes.stream().map(quiz -> {
            quiz.setQuestions(questionClient.getQuestionOfQuiz(quiz.getId()));
            return quiz;
        }).collect(Collectors.toList());

      return newQuizList;
    }

    @Override
    public Quiz getById(Long id) {
        Quiz quiz= quizRepo.findById(id).orElseThrow(() -> new RuntimeException("Id Not Found "));

        quiz.setQuestions(questionClient.getQuestionOfQuiz(quiz.getId()));
        return quiz;
    }
}
