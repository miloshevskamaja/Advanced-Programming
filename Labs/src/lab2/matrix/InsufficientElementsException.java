package lab2.matrix;

public class InsufficientElementsException extends Exception{
    public InsufficientElementsException() {
        super(String.format("Insufficient number of elements"));
    }
}
