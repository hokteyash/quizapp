package com.hokte.quizapp.controllers;

import com.hokte.quizapp.dto.QuestionWrapper;
import com.hokte.quizapp.dto.QuizResponse;
import com.hokte.quizapp.models.Quiz;
import com.hokte.quizapp.services.QuestionService;
import com.hokte.quizapp.services.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam int numQuestions, @RequestParam String title) {
        return quizService.createQuiz(category,numQuestions,title);
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuiz(@PathVariable int id) {
        return quizService.getQuizQuestions(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> caculateQuizScore(@PathVariable int id, @RequestBody List<QuizResponse> quizResponses) {
        return quizService.calculateQuizScore(id,quizResponses);
    }
}

