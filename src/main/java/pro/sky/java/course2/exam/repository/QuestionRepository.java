package pro.sky.java.course2.exam.repository;

import pro.sky.java.course2.exam.model.Question;
import java.util.Collection;

public interface QuestionRepository {
    Question add(Question question);
    Question remove(Question question);
    Collection<Question> getAll();
}