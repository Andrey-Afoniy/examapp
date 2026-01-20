package com.example.examapp;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {

    @Mock
    private JavaQuestionService javaQuestionService;

    @InjectMocks
    private ExaminerServiceImpl examinerService;

    @Test
    void testGetQuestions() {
        Set<Question> testQuestions = new HashSet<>();
        testQuestions.add(new Question("Q1", "A1"));
        testQuestions.add(new Question("Q2", "A2"));
        testQuestions.add(new Question("Q3", "A3"));

        when(javaQuestionService.getAll()).thenReturn(testQuestions);
        when(javaQuestionService.getRandomQuestion())
                .thenReturn(
                        new Question("Q1", "A1"),
                        new Question("Q2", "A2")
                );

        Collection<Question> result = examinerService.getQuestions(2);

        assertEquals(2, result.size());
        verify(javaQuestionService, times(2)).getRandomQuestion();
    }

    @Test
    void testGetQuestionsTooMany() {
        Set<Question> testQuestions = new HashSet<>();
        testQuestions.add(new Question("Q1", "A1"));

        when(javaQuestionService.getAll()).thenReturn(testQuestions);

        assertThrows(ResponseStatusException.class, () -> {
            examinerService.getQuestions(2);
        });
    }

    @Test
    void testGetZeroQuestions() {
        Set<Question> testQuestions = new HashSet<>();
        testQuestions.add(new Question("Q1", "A1"));

        when(javaQuestionService.getAll()).thenReturn(testQuestions);

        Collection<Question> result = examinerService.getQuestions(0);

        assertTrue(result.isEmpty());
        verify(javaQuestionService, never()).getRandomQuestion();
    }
}