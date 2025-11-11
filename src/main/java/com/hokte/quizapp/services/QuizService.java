package com.hokte.quizapp.services;

import com.hokte.quizapp.dto.QuestionWrapper;
import com.hokte.quizapp.dto.QuizResponse;
import com.hokte.quizapp.models.Question;
import com.hokte.quizapp.models.Quiz;
import com.hokte.quizapp.repo.QuestionRepo;
import com.hokte.quizapp.repo.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuizRepo quizRepo;

    @Autowired
    private QuestionRepo questionRepo;

    public ResponseEntity<String> createQuiz(String category, int numQuestions, String title) {
        try{
            List<Question> questions = questionRepo.findRandomQuestionsByCategory(category,numQuestions);
            if(questions.isEmpty()){
                return new ResponseEntity<>("Not enough questions available for the given category", HttpStatus.BAD_REQUEST);
            }
            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setQuestions(questions);
            quizRepo.save(quiz);
            return new ResponseEntity<>("Quiz created successfully", HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>("Error while creating Quiz", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(int id) {
        try{
            Optional<Quiz> quiz = quizRepo.findById(id);
            if(quiz.isEmpty()){
                throw new Exception("Quiz not found with id: " + id);
            }
            List<Question> questionFromDB = quiz.get().getQuestions();
            List<QuestionWrapper> questionWrappers = new ArrayList<>();
            for (Question q : questionFromDB) {
                QuestionWrapper questionWrapper = new QuestionWrapper(q.getId(),q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
                questionWrappers.add(questionWrapper);
            }
            return new ResponseEntity<>(questionWrappers,HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(new ArrayList<>(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<Integer> calculateQuizScore(int id, List<QuizResponse> quizResponses) {
        List<Question> quiz = quizRepo.findById(id).get().getQuestions();
        int score = 0;
        for(int i=0;i<quiz.size();i++){
            if(quiz.get(i).getRightAnswer().equals(quizResponses.get(i).getAnswer())){
                score++;
            }
        }
        return new ResponseEntity<>(score,HttpStatus.OK);
    }
}
