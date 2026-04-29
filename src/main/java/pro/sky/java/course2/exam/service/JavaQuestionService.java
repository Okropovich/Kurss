package pro.sky.java.course2.exam.service;

import org.springframework.stereotype.Service;
import pro.sky.java.course2.exam.model.Question;
import pro.sky.java.course2.exam.repository.QuestionRepository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

@Service("javaQuestionService")
public class JavaQuestionService implements QuestionService {
    private final QuestionRepository repository;
    private final Random random = new Random();

    public JavaQuestionService(QuestionRepository javaQuestionRepository) {
        this.repository = javaQuestionRepository;
    }

    @Override
    public Question add(String question, String answer) { return repository.add(new Question(question, answer)); }
    @Override
    public Question add(Question question) { return repository.add(question); }
    @Override
    public Question remove(Question question) { return repository.remove(question); }
    @Override
    public Collection<Question> getAll() { return repository.getAll(); }

    @Override
    public Question getRandomQuestion() {
        List<Question> all = new ArrayList<>(repository.getAll());
        if (all.isEmpty()) return null;
        return all.get(random.nextInt(all.size()));
    }
}