package pro.sky.java.course2.exam.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pro.sky.java.course2.exam.model.Question;
import pro.sky.java.course2.exam.repository.QuestionRepository;

import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JavaQuestionServiceTest {

    @Mock
    private QuestionRepository repository;

    @InjectMocks
    private JavaQuestionService out;

    private final Question TEST_QUESTION = new Question("Q", "A");

    @Test
    void shouldAddQuestion() {
        when(repository.add(TEST_QUESTION)).thenReturn(TEST_QUESTION);
        assertEquals(TEST_QUESTION, out.add(TEST_QUESTION));
        verify(repository, times(1)).add(TEST_QUESTION);
    }

    @Test
    void shouldRemoveQuestion() {
        when(repository.remove(TEST_QUESTION)).thenReturn(TEST_QUESTION);
        assertEquals(TEST_QUESTION, out.remove(TEST_QUESTION));
        verify(repository, times(1)).remove(TEST_QUESTION);
    }

    @Test
    void shouldGetAllQuestions() {
        when(repository.getAll()).thenReturn(List.of(TEST_QUESTION));
        Collection<Question> result = out.getAll();
        assertEquals(1, result.size());
        assertTrue(result.contains(TEST_QUESTION));
    }

    @Test
    void shouldGetRandomQuestion() {
        when(repository.getAll()).thenReturn(List.of(TEST_QUESTION));
        Question result = out.getRandomQuestion();
        assertEquals(TEST_QUESTION, result);
    }
}