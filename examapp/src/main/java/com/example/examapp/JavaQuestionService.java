package com.example.examapp;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {
    private final Set<Question> questions = new HashSet<>();
    private final Random random = new Random();

    @Override
    public Question add(String question, String answer) {
        Question newQuestion = new Question(question, answer);
        questions.add(newQuestion);
        return newQuestion;
    }

    @Override
    public Question remove(String question, String answer) {
        Question questionToRemove = new Question(question, answer);
        if (questions.remove(questionToRemove)) {
            return questionToRemove;
        }
        throw new IllegalArgumentException("Question not found");
    }

    @Override
    public Collection<Question> getAll() {
        return Collections.unmodifiableSet(questions);

    }

    @Override
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            throw new IllegalStateException("No questions available");
        }
        int randomIndex = random.nextInt(questions.size());
        return questions.stream()
                .skip(randomIndex)
                .findFirst()
                .orElseThrow();
    }
}