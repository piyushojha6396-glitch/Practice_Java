import java.nio.InvalidMarkException;

public class CustomException {
    public static void main(String[] args) {


        try{
            setMark(120);
        }
        catch (InvalidMarksException e){
            System.out.println("exception: "+e.getMessage());
        }
    }
    public static void setMark(int marks) throws InvalidMarksException {
        if(marks==0 || marks>100){
            throw new InvalidMarksException("Marks must be between 0 to 100");
        }
        System.out.println("Marked saved in Db");
    }
}
class InvalidMarksException extends Exception{
    public InvalidMarksException(String message){
        super(message);
    }
}
