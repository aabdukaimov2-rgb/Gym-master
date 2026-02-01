import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Map;

@Test
void testGetTrainingSessionsForDaySingleSession() {
    Timetable timetable = new Timetable();

    Group group = new Group("Акробатика для детей", Age.CHILD, 60);
    Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
    TrainingSession singleTrainingSession = new TrainingSession(
            group, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0)
    );

    timetable.addNewTrainingSession(singleTrainingSession);

    // За понедельник вернулось одно занятие
    List<TrainingSession> mondaySessions =
            timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
    assertEquals(1, mondaySessions.size());
    assertEquals(singleTrainingSession, mondaySessions.get(0));

    // За вторник не вернулось занятий
    List<TrainingSession> tuesdaySessions =
            timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
    assertTrue(tuesdaySessions.isEmpty());
}
