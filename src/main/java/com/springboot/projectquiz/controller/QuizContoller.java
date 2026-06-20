package com.springboot.projectquiz.controller;

import com.springboot.projectquiz.Entities.QuestionWrapper;
import com.springboot.projectquiz.Entities.Response;
import com.springboot.projectquiz.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizContoller {

    @Autowired
    QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam int numQ, @RequestParam String title){
        return ResponseEntity.ok(quizService.createQuiz(category,numQ,title));
    }

    @GetMapping("/test/get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(@PathVariable Integer id) {

        return ResponseEntity.ok(quizService.getQuizQuestion(id));
    }

    @PostMapping("/test/submit/{id}")
    public ResponseEntity<String> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> response) {

        return ResponseEntity.ok(quizService.calculateResult(id, response));
    }

}
