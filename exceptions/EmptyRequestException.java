package exceptions;

public class EmptyRequestException extends Exception {
    public EmptyRequestException(String msg) {
        super(msg);
    }
}