package aud4.calculator;

public class Devision implements Strategy{
    @Override
    public double calculate(double num1, double num2) {
        if(num2!=0) {
            return num1 / num2;
        } else return num1;
    }
}
