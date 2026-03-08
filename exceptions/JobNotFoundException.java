package exceptions;

public class JobNotFoundException extends Exception {
    public JobNotFoundException(String msg) {
        super(msg);
    }
}
