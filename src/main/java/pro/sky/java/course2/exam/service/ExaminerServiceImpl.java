package pro.sky.java.course2.exam.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pro.sky.java.course2.exam.model.Question;
import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    private final List<QuestionService> services;

    public ExaminerServiceImpl(List<QuestionService> services) {
        this.services = services;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        int total = services.stream().mapToInt(s -> s.getAll().size()).sum();
        if (amount > total || amount <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Некорректное количество вопросов");
        }

        Set<Question> result = new HashSet<>();
        Random random = new Random();
        while (result.size() < amount) {
            QuestionService randomService = services.get(random.nextInt(services.size()));
            if (!randomService.getAll().isEmpty()) {
                result.add(randomService.getRandomQuestion());
            }
        }
        return result;
    }
}