package lab2.matrix;

public class InvalidRowNumberException extends Exception{
    public InvalidRowNumberException() {
        super(String.format("Invalid row number"));
    }
}
