package com.example.examapp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class JavaQuestionServiceTest {

    private JavaQuestionService javaQuestionService;

    @BeforeEach
    void setUp() {
        javaQuestionService = new JavaQuestionService();
    }

    @Test
    void testAddQuestion() {
        Question result = javaQuestionService.add("Что такое Java?", "Язык программирования");

        assertNotNull(result);
        assertEquals("Что такое Java?", result.getQuestion());
        assertEquals("Язык программирования", result.getAnswer());

        Collection<Question> allQuestions = javaQuestionService.getAll();
        assertEquals(1, allQuestions.size());
    }

    @Test
    void testAddDuplicateQuestion() {
        javaQuestionService.add("Вопрос", "Ответ");
        javaQuestionService.add("Вопрос", "Ответ");

        assertEquals(1, javaQuestionService.getAll().size());
    }

    @Test
    void testRemoveQuestion() {
        javaQuestionService.add("Вопрос", "Ответ");

        Question removed = javaQuestionService.remove("Вопрос", "Ответ");

        assertNotNull(removed);
        assertTrue(javaQuestionService.getAll().isEmpty());
    }

    @Test
    void testRemoveNonExistentQuestion() {
        assertThrows(IllegalArgumentException.class, () -> {
            javaQuestionService.remove("Несуществующий", "Вопрос");
        });
    }

    @Test
    void testGetRandomQuestion() {

        javaQuestionService.add("В1", "О1");
        javaQuestionService.add("В2", "О2");
        javaQuestionService.add("В3", "О3");

        Question random = javaQuestionService.getRandomQuestion();

        assertNotNull(random);
        assertTrue(random.getQuestion().startsWith("В"));
    }

    @Test
    void testGetRandomQuestionFromEmpty() {

        assertThrows(IllegalStateException.class, () -> {
            javaQuestionService.getRandomQuestion();
        });
    }
}