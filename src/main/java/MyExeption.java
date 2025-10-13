import java.io.IOException;

public class MyExeption extends RuntimeException {
    public MyExeption() {
        super();
    }

    public MyExeption(String message) {
        super(message);
    }

    public MyExeption(String message, Throwable cause) {
        super(message, cause);
    }

    public MyExeption(Throwable cause) {
        super(cause);
    }
}