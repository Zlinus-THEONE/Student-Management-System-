package Exceptions;

public class DuplicateUsersException extends Exception{
    public DuplicateUsersException(String message) {
        super(message);
    }
}
