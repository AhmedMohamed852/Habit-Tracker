package ahmed.com.springboot.habittracker.CustomExceptions;

public class InvalidUserNameOrPasswordException extends RuntimeException {
    public InvalidUserNameOrPasswordException() {
        super("Invalid.username.or.password");
    }
}
