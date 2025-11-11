package com.hokte.quizapp.repo;

import com.hokte.quizapp.models.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepo extends JpaRepository<Question,Integer> {
    public List<Question> findByCategory(String category);
    @Query(value = "select * from question where category=:category order by random() limit :numQuestions", nativeQuery = true)
    public List<Question> findRandomQuestionsByCategory(@Param("category") String category, @Param("numQuestions") int numQuestions);
}
