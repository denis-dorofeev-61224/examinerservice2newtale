package pro.skyjava.course2.examinerservice2newtale.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import pro.skyjava.course2.examinerservice2newtale.domain.ExamSchedule;

@RestController


public class ScheduleController {

    @GetMapping("/schedule")
    public ExamSchedule getSchedule() {
        return new ExamSchedule("Здесь будет расписание экзамена");
    }
}
