package com.springboot.projectquiz.service;

import com.springboot.projectquiz.Entities.Question;
import com.springboot.projectquiz.dao.DaoQuestion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.springboot.projectquiz.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Map;

@Service
public class QuestionService {

    @Autowired
    DaoQuestion daoQuestion;

    //All Question
    public List<Question> getAllQuestion() {
        return daoQuestion.findAll();
    }

    public Question addQuestion(Question question) {
        return daoQuestion.save(question);
    }

    public List<Question> addAllQuestion(List<Question> questions) {
        return daoQuestion.saveAll(questions);
    }

    public List<Question> levelwiseQuestion(String level) {
        return daoQuestion.findByLevel(level);
    }

    public List<Question> getByCategory(String category) {
        return daoQuestion.findByCategory(category);
    }

    public boolean deleteQuestion(int id) {

        if (!daoQuestion.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Question with id " + id + " not found");
        }

        daoQuestion.deleteById(id);
        return true;
    }

    // Delete all question
    public void allDelete() {
        daoQuestion.deleteAll();
    }

    //specific variable update
    public Question updateQuestion(int id, Map<String, Object> update) {
        Question q = daoQuestion.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Question with id " + id + " not found"));

        if (update.containsKey("question")) {
            q.setQuestion((String) update.get("question"));
        }

        if (update.containsKey("option1")) {
            q.setOption1((String) update.get("option1"));
        }
        if (update.containsKey("option2")) {
            q.setOption2((String) update.get("option2"));
        }
        if (update.containsKey("option3")) {
            q.setOption3((String) update.get("option3"));
        }
        if (update.containsKey("option4")) {
            q.setOption4((String) update.get("option4"));
        }
        if (update.containsKey("correct_answer")) {
            q.setCorrect_answer((String) update.get("correct_answer"));
        }

        if (update.containsKey("level")) {
            q.setLevel((String) update.get("level"));
        }

        if (update.containsKey("category")) {
            q.setCategory((String) update.get("category"));
        }

        return daoQuestion.save(q);
    }

    //put-update whole body
    public Question updateWholeBody(int id, Question question){

        if(!daoQuestion.existsById(id)){
            throw new ResourceNotFoundException(
                    "Question with id " + id + " not found");
        }

        question.setId(id);
        return daoQuestion.save(question);
    }


}