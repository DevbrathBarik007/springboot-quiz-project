package com.springboot.projectquiz.controller;

import com.springboot.projectquiz.Entities.Question;
import com.springboot.projectquiz.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    //All questions
    @GetMapping("/allquestions")
    public List<Question> getAllQuestion() {
        System.out.println("All Question");
        return questionService.getAllQuestion();
    }

    //add Single question
    @PostMapping("/addquestion")
    public ResponseEntity<Question> addQuestion(@Valid @RequestBody Question question) {
        Question q = questionService.addQuestion(question);
        return ResponseEntity.status(HttpStatus.CREATED).body(q);
    }

    //Add All Question
    @PostMapping("/addallquestions")
    public ResponseEntity<List<Question>> addAllQuestion(@Valid @RequestBody List<Question> questions) {
        List<Question> q = questionService.addAllQuestion(questions);
        return ResponseEntity.status(HttpStatus.CREATED).body(q);
    }

    //Find level by Easy/Medium
    @GetMapping("/level/{level}")
    public ResponseEntity<List<Question>> levelWise(@PathVariable String level) {
        List<Question> q = questionService.levelwiseQuestion(level);
        if (q.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(q);
    }

    //Find Category-wise Question
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Question>> getByCategory(@PathVariable String category) {
        List<Question> q = questionService.getByCategory(category);
        if (q.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(q);
    }

    //delete a single id
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable int id) {
        boolean deleted = questionService.deleteQuestion(id);
        if (deleted) {
            return ResponseEntity.ok("Question is Deleted");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Question not Found...!Not Deleted");
    }

    //delete all question
    @DeleteMapping("/delete/allquestions")
    public ResponseEntity<String> deleteAllQuestions(){
        questionService.allDelete();
        return ResponseEntity.ok("Successfully Deleted");
    }

    //update a specific variable
    @PatchMapping("/update/{id}")
    public ResponseEntity<Question> updateQus(@PathVariable int id, @RequestBody Map<String, Object> update) {
        Question q = questionService.updateQuestion(id, update);
        return ResponseEntity.ok(q);
    }

    //update whole body
    @PutMapping("/update/body/{id}")
    public ResponseEntity<Question> updateBody(
            @PathVariable int id,
            @Valid @RequestBody Question question) {

        Question q = questionService.updateWholeBody(id, question);
        return ResponseEntity.ok(q);
    }

}