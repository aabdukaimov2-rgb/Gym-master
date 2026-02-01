public class CounterOfTrainings {
    // Тренер (используем объект класса Coach)
    public final Coach coach;
    // Количество тренировок в неделю
    public final int count;

    public CounterOfTrainings(Coach coach, int count) {
        this.coach = coach;
        this.count = count;
    }

    @Override
    public String toString() {
        // Выводим имя тренера и количество его занятий
        return coach.getFullName() + ": " + count;
    }
}