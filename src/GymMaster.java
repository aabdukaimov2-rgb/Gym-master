import java.util.List;

public class GymMaster {
    public static void main(String[] args) {
        Timetable gymSchedule = new Timetable();

        // Создаем тренеров
        Coach coach1 = new Coach("Шмотков", "В.", "В.");
        Coach coach2 = new Coach("Семёнов", "В.", "К.");
        Coach coach3 = new Coach("Тихомиров", "А.", "Е.");
        Coach coach4 = new Coach("Беляев", "Е.", "В.");
        Coach coach5 = new Coach("Морев", "Е.", "В.");
        Coach coach6 = new Coach("Уксусов", "Н.", "А.");
        Coach coach7 = new Coach("Смирнов", "Н.", "А.");
        Coach coach8 = new Coach("Миронов", "Ю.", "Б.");
        Coach coach9 = new Coach("Топрова", "А.", "С.");
        Coach coach10 = new Coach("Страшная", "А.", "С.");
        Coach coach11 = new Coach("Веселов", "С.", "А.");
        Coach coach12 = new Coach("Волкова", "Г.", "Ю.");


        // Создаем группы
        Group group1 = new Group("Группа 1", Age.CHILD, 60);
        Group group2 = new Group("Группа 2", Age.ADULT, 90);
        Group group3 = new Group("Группа 3", Age.ADULT, 60);
        Group group4 = new Group("Группа 4", Age.CHILD, 60);
        Group group8 = new Group("Группа 8", Age.ADULT, 90);
        Group group11 = new Group("Группа 11", Age.CHILD, 60);
        Group group13 = new Group("Группа 13", Age.ADULT, 60);
        Group group15 = new Group("Группа 15", Age.CHILD, 90);
        Group group18 = new Group("Группа 18", Age.ADULT, 60);
        Group group88 = new Group("Группа 88", Age.CHILD, 60);

        // ПОНЕДЕЛЬНИК
        gymSchedule.addNewTrainingSession(new TrainingSession(group1, coach1,
                DayOfWeek.MONDAY, new TimeOfDay(10, 0)));
        gymSchedule.addNewTrainingSession(new TrainingSession(group2, coach1,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0)));
        gymSchedule.addNewTrainingSession(new TrainingSession(group18, coach2,
                DayOfWeek.MONDAY, new TimeOfDay(14, 0)));

        // ВТОРНИК
        gymSchedule.addNewTrainingSession(new TrainingSession(group3, coach2,
                DayOfWeek.TUESDAY, new TimeOfDay(12, 0)));
        gymSchedule.addNewTrainingSession(new TrainingSession(group2, coach1,
                DayOfWeek.TUESDAY, new TimeOfDay(15, 0)));

        // СРЕДА
        gymSchedule.addNewTrainingSession(new TrainingSession(group1, coach3,
                DayOfWeek.WEDNESDAY, new TimeOfDay(10, 0)));
        gymSchedule.addNewTrainingSession(new TrainingSession(group2, coach4,
                DayOfWeek.WEDNESDAY, new TimeOfDay(12, 0)));
        gymSchedule.addNewTrainingSession(new TrainingSession(group4, coach5,
                DayOfWeek.WEDNESDAY, new TimeOfDay(14, 0)));

        // ЧЕТВЕРГ
        gymSchedule.addNewTrainingSession(new TrainingSession(group15, coach6,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0)));
        gymSchedule.addNewTrainingSession(new TrainingSession(group15, coach7,
                DayOfWeek.THURSDAY, new TimeOfDay(15, 0)));

        // ПЯТНИЦА
        gymSchedule.addNewTrainingSession(new TrainingSession(group11, coach8,
                DayOfWeek.FRIDAY, new TimeOfDay(10, 0)));
        gymSchedule.addNewTrainingSession(new TrainingSession(group88, coach9,
                DayOfWeek.FRIDAY, new TimeOfDay(12, 0)));
        gymSchedule.addNewTrainingSession(new TrainingSession(group8, coach10,
                DayOfWeek.FRIDAY, new TimeOfDay(14, 0)));

        // СУББОТА
        gymSchedule.addNewTrainingSession(new TrainingSession(group13, coach11,
                DayOfWeek.SATURDAY, new TimeOfDay(13, 0)));
        gymSchedule.addNewTrainingSession(new TrainingSession(group4, coach12,
                DayOfWeek.SATURDAY, new TimeOfDay(15, 0)));


        // 1. Проверяем расписание на понедельник
        System.out.println("Расписание на ПОНЕДЕЛЬНИК:");
        for (TrainingSession s : gymSchedule.getTrainingSessionsForDay(DayOfWeek.MONDAY)) {
            System.out.println("  - " + s.getTimeOfDay() + " | " + s.getGroup().getTitle() + " | " + s.getCoach());
        }

        System.out.println();

        // 2. Проверяем конкретное время
        System.out.println("Кто тренирует в Пн в 13:00?");
        for (TrainingSession s : gymSchedule.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY,
                new TimeOfDay(13, 0))) {
            System.out.println("  - " + s.getCoach().getFullName());
        }

        System.out.println();

        // 3. Выводим статистику тренеров
        System.out.println("Статистика по тренерам (кто ведёт больше всех):");
        List<CounterOfTrainings> stats = gymSchedule.getCountByCoaches();

        for (CounterOfTrainings stat : stats) {
            System.out.println(stat);
        }

    }
}
