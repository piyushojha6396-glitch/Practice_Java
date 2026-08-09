package CustomException;

public class InsufficientBalException extends Exception{
    public InsufficientBalException(String message){
        super(message);
    }

}
