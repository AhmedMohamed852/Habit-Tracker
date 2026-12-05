package ahmed.com.springboot.habittracker.CustomExceptions;

public class HabitLogNotFoundException extends RuntimeException{
    public HabitLogNotFoundException() {
        super("Habit.NotFound.Exception");
    }
}
