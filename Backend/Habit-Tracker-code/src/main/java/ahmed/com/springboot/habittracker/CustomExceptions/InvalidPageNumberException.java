package ahmed.com.springboot.habittracker.CustomExceptions;

public class InvalidPageNumberException extends IllegalArgumentException {

    public InvalidPageNumberException() {
        super("Page.number.must.be.at.least.1");
    }

    }

