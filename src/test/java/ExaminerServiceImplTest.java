package pro.sky.java.course2.exam.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import pro.sky.java.course2.exam.model.Question;

import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {

    @Mock
    private QuestionService javaService;
    @Mock
    private QuestionService mathService;

    private ExaminerServiceImpl out;

    @BeforeEach
    void setUp() {
        // Передаем список моков в конструктор
        out = new ExaminerServiceImpl(List.of(javaService, mathService));
    }

    @Test
    void shouldReturnRequestedAmountOfQuestions() {
        Question q1 = new Question("J1", "A1");
        Question q2 = new Question("M1", "A2");

        when(javaService.getAll()).thenReturn(List.of(q1));
        when(mathService.getAll()).thenReturn(List.of(q2));

        when(javaService.getRandomQuestion()).thenReturn(q1);
        when(mathService.getRandomQuestion()).thenReturn(q2);

        Collection<Question> result = out.getQuestions(2);

        assertEquals(2, result.size());
        assertTrue(result.contains(q1));
        assertTrue(result.contains(q2));
    }

    @Test
    void shouldThrowExceptionWhenAmountIsTooBig() {
        when(javaService.getAll()).thenReturn(List.of());
        when(mathService.getAll()).thenReturn(List.of());

        assertThrows(ResponseStatusException.class, () -> out.getQuestions(5));
    }
}