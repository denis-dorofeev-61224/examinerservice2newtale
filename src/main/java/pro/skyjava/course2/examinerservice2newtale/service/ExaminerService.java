package pro.skyjava.course2.examinerservice2newtale.service;
import pro.skyjava.course2.examinerservice2newtale.domain.Question;
import java.util.Collection;

public interface ExaminerService {
    Collection<Question> getQuestions(int amount);

}
