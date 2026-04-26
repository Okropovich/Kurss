package pro.sky.java.course2.exam.service;

import pro.sky.java.course2.exam.model.Question;
import java.util.Collection;

public interface ExaminerService {
    Collection<Question> getQuestions(int amount);
}