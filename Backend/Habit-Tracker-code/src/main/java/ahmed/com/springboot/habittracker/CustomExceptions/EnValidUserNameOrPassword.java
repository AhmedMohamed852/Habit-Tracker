package ahmed.com.springboot.habittracker.CustomExceptions;

public class EnValidUserNameOrPassword extends RuntimeException {
    public EnValidUserNameOrPassword() {
        super("Invalid.username.or.password");
    }
}
