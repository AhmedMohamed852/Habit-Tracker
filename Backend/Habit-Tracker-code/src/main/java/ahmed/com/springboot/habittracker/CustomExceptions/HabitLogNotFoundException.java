package ahmed.com.springboot.habittracker.CustomExceptions;

public class HabitLogNotFoundException extends RuntimeException{
    public HabitLogNotFoundException() {
        super("HabitLog.NotFound.Exception");
    }
}
