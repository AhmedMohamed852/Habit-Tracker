package ahmed.com.springboot.habittracker.CustomExceptions;

public class HabitNotFoundException extends RuntimeException{
    public HabitNotFoundException() {
        super("Habit.NotFound.Exception");
    }
}
