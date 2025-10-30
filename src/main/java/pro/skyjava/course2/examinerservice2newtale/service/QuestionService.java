package pro.skyjava.course2.examinerservice2newtale.service;
import pro.skyjava.course2.examinerservice2newtale.domain.Question;
import java.util.Collection;


public interface QuestionService {

    // Добавить вопрос
    Question add(String question, String answer);

    // Удалить вопрос
    Question remove(String question, String answer);

    // Получить все вопросы
    Collection<Question> getAll();

    // Получить случайный вопрос
    Question getRandomQuestion();

}
