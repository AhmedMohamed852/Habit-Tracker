package ahmed.com.springboot.habittracker.CustomExceptions;

public class UserIdNotFoundException extends RuntimeException {
    public UserIdNotFoundException() {
        super("UserId.NotFound.Exception");
    }
}
