package com.quiz.services.impl;
import com.quiz.entities.Quiz;
import com.quiz.reporitories.QuizRepository;
import com.quiz.services.QuizServices;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;


@Service

public class QuizServiceImpl implements QuizServices {
    private final QuizRepository quizRepository;

    public QuizServiceImpl(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    @Override
    public Quiz add(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    @Override
    public List<Quiz> get() {
        return quizRepository.findAll();
    }

    @Override
    public Quiz get(Long id) {
        return  quizRepository.findById(id).orElseThrow(() ->  new EntityNotFoundException("Quiz not found"));
    }
}
