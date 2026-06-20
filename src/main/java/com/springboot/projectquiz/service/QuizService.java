package com.springboot.projectquiz.service;

import com.springboot.projectquiz.Entities.Question;
import com.springboot.projectquiz.Entities.QuestionWrapper;
import com.springboot.projectquiz.Entities.Quiz;
import com.springboot.projectquiz.Entities.Response;
import com.springboot.projectquiz.dao.DaoQuestion;
import com.springboot.projectquiz.dao.QuizDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    QuizDao quizDao;

    @Autowired
    DaoQuestion daoQuestion;


    public String createQuiz(String category, int numQ, String title) {

        List<Question> questions = daoQuestion.findRandomQuestionByCategory(category, numQ);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizDao.save(quiz);
        return "Quiz Created Successfully";
    }

    public List<QuestionWrapper> getQuizQuestion(Integer id) {
        Optional<Quiz> quiz = quizDao.findById(id);
        List<Question> questionFromDB = quiz.get().getQuestions();
        List<QuestionWrapper> questionForUser = new ArrayList<>();

        for (Question q : questionFromDB) {
            QuestionWrapper qw = new QuestionWrapper(
                    q.getId(),
                    q.getQuestion(),
                    q.getOption1(),
                    q.getOption2(),
                    q.getOption3(),
                    q.getOption4()
            );
            questionForUser.add(qw);
        }
        return questionForUser;
    }

    public String calculateResult(Integer id, List<Response> responses) {

        Quiz quiz = quizDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        List<Question> questions = quiz.getQuestions();

        int right = 0;

        for (int i = 0; i < responses.size(); i++) {
            if (responses.get(i).getResponse()
                    .equals(questions.get(i).getCorrect_answer())) {
                right++;
            }
        }
        return "Correct answer is :- " + right + "/" + questions.size();
    }

}
