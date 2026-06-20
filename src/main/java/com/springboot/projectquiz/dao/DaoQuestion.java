package com.springboot.projectquiz.dao;

import com.springboot.projectquiz.Entities.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DaoQuestion extends JpaRepository<Question,Integer> {

    //Custom Method
    List<Question> findByLevel(String level);
    List<Question> findByCategory(String category);

    //quiz-Method Custom Method
    @Query(value = "SELECT * FROM question q WHERE q.category= :category ORDER BY RAND() LIMIT :numQ", nativeQuery = true)
    List<Question> findRandomQuestionByCategory(@Param("category") String category, @Param("numQ") int numQ);
}
