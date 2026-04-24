package com.example.quiz.service;

import com.example.quiz.model.Question;
import com.example.quiz.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class QuizService {

    private final QuestionRepository repository;

    public QuizService(QuestionRepository repository) {
        this.repository = repository;
    }

    public List<Question> getQuestions(String subject, String level) {
        return repository.findBySubjectAndLevel(subject, level);
    }

    public List<Question> getQuestions(String subject, String level, int limite) {
        List<Question> all = new ArrayList<>(repository.findBySubjectAndLevel(subject, level));
        Collections.shuffle(all);
        return all.size() > limite ? all.subList(0, limite) : all;
    }

    public boolean checkAnswer(Long id, String answer) {
        return repository.findById(id)
                .map(q -> q.getCorrectAnswer().equalsIgnoreCase(answer.trim()))
                .orElse(false);
    }
}