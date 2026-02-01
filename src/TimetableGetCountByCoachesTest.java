import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


class TimetableGetCountByCoachesTest {

    //Один тренер — несколько тренировок
    @Test
    void testSingleCoachMultipleTrainings() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Иванов", "И.", "И.");
        Group group = new Group("Дети", Age.CHILD, 60);

        timetable.addNewTrainingSession(
                new TrainingSession(group, coach, DayOfWeek.MONDAY, new TimeOfDay(10, 0))
        );
        timetable.addNewTrainingSession(
                new TrainingSession(group, coach, DayOfWeek.TUESDAY, new TimeOfDay(11, 0))
        );

        List<CounterOfTrainings> result = timetable.getCountByCoaches();

        assertEquals(1, result.size());
        assertEquals(coach, result.get(0).coach);
        assertEquals(2, result.get(0).count);
    }

    //Несколько тренеров — проверка сортировки
    @Test
    void testMultipleCoachesSortedByCountDesc() {
        Timetable timetable = new Timetable();

        Coach coach1 = new Coach("Петров", "П.", "П.");
        Coach coach2 = new Coach("Сидоров", "С.", "С.");

        Group group = new Group("Взрослые", Age.ADULT, 90);

        // coach1 — 3 тренировки
        timetable.addNewTrainingSession(new TrainingSession(group, coach1,
                DayOfWeek.MONDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group, coach1,
                DayOfWeek.TUESDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group, coach1,
                DayOfWeek.WEDNESDAY, new TimeOfDay(10, 0)));

        // coach2 — 1 тренировка
        timetable.addNewTrainingSession(new TrainingSession(group, coach2, DayOfWeek.MONDAY, new TimeOfDay(12, 0)));

        List<CounterOfTrainings> result = timetable.getCountByCoaches();

        assertEquals(2, result.size());
        assertEquals(coach1, result.get(0).coach);
        assertEquals(3, result.get(0).count);
        assertEquals(coach2, result.get(1).coach);
        assertEquals(1, result.get(1).count);
    }

    //Пустое расписание
    @Test
    void testEmptyTimetable() {
        Timetable timetable = new Timetable();

        List<CounterOfTrainings> result = timetable.getCountByCoaches();

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}

