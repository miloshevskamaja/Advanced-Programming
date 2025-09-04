package lab2.matrix;

public class InvalidColumnNumberException extends Exception{
    public InvalidColumnNumberException() {
        super(String.format("Invalid column number"));
    }
}
