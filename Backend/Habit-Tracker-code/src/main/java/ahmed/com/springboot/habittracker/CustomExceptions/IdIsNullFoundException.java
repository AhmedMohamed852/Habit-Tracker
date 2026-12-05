package ahmed.com.springboot.habittracker.CustomExceptions;

public class IdIsNullFoundException extends RuntimeException {
    public IdIsNullFoundException(){
        super("Id.IsNull.Exception");
    }
}
