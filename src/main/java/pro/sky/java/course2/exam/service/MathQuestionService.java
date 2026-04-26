package pro.sky.java.course2.exam.service;

import org.springframework.stereotype.Service;
import pro.sky.java.course2.exam.model.Question;
import pro.sky.java.course2.exam.repository.QuestionRepository;

import java.util.*;

@Service("mathQuestionService") // Это имя Spring ищет в контроллере
public class MathQuestionService implements QuestionService {

    private final QuestionRepository repository;
    private final Random random = new Random();

    // Spring подставит сюда MathQuestionRepository
    public MathQuestionService(QuestionRepository mathQuestionRepository) {
        this.repository = mathQuestionRepository;
    }

    @Override
    public Question add(String question, String answer) {
        return repository.add(new Question(question, answer));
    }

    @Override
    public Question add(Question question) {
        return repository.add(question);
    }

    @Override
    public Question remove(Question question) {
        return repository.remove(question);
    }

    @Override
    public Collection<Question> getAll() {
        return repository.getAll();
    }

    @Override
    public Question getRandomQuestion() {
        List<Question> allQuestions = new ArrayList<>(repository.getAll());
        if (allQuestions.isEmpty()) {
            return null;
        }
        return allQuestions.get(random.nextInt(allQuestions.size()));
    }
}