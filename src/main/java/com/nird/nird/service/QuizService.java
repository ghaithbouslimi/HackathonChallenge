package com.nird.nird.service;

import com.nird.nird.entity.Quiz;
import com.nird.nird.repository.QuizInterface;
import org.springframework.stereotype.Service;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuizService {
    private final QuizInterface quizRepository;

    public QuizService(QuizInterface quizRepository) {
        this.quizRepository = quizRepository;
    }

    public Quiz createQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }

    public Quiz getQuizById(Long id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found with id " + id));
    }


    public void deleteQuiz(Long id) {
        quizRepository.deleteById(id);
    }
}
