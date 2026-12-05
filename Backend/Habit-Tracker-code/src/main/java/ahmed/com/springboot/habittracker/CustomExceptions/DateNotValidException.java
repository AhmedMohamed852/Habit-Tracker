package ahmed.com.springboot.habittracker.CustomExceptions;

public class DateNotValidException extends RuntimeException
{
    public DateNotValidException()
    {
        super("Date.not.valid");
    }
}
