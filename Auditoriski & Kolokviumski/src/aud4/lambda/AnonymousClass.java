package aud4.lambda;

//usually used with nonFunctional interfaces (because with functional interface we use lambda expressions)
public class AnonymousClass {
    FunctionalInterface Addition= new FunctionalInterface() {
        @Override
        public double doOperation(double a, double b) {
            return a+b;
        }
    };

    public static void main(String[] args) {
        AnonymousClass example = new AnonymousClass();
        System.out.println(example.Addition.doOperation(5,7));
    }
}
