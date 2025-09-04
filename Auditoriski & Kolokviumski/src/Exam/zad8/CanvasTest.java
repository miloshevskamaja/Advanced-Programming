package Exam.zad8;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

class InvalidIDException extends Exception{
    public InvalidIDException(String id) {
        super(String.format("ID %s is not valid",id));
    }
}
class InvalidDimensionException extends Exception{
    public InvalidDimensionException() {
        super("Dimension 0 is not allowed!");
    }
}
class Shape implements Comparable<Shape>{
    Integer shape;
    String id;

    public Shape(Integer shape, String id) {
        this.shape = shape;
        this.id = id;
    }

    public double calculateArea(){
        return 0.0;
    }
    public double calculatePerimeter(){
        return 0.0;
    }

    public static Shape createShape(String line) throws InvalidIDException, InvalidDimensionException {
        String[] parts=line.split("\\s+");
        if((parts[1].length()!=6) || parts[1].contains(".") || parts[1].contains("@") || parts[1].contains("#") || parts[1].contains("$")|| parts[1].contains("*"))
            throw new InvalidIDException(parts[1]);
        if(Double.parseDouble(parts[2])==0 || ((parts.length==4) && Double.parseDouble(parts[3])==0.0))
            throw new InvalidDimensionException();
        if(parts[0].equals("1")){
            return new Circle(Integer.parseInt(parts[0]),parts[1],Double.parseDouble(parts[2]));
        } else if(parts[0].equals("2")){
            return new Square(Integer.parseInt(parts[0]),parts[1],Double.parseDouble(parts[2]));
        } else{
            return new Rectangle(Integer.parseInt(parts[0]),parts[1],Double.parseDouble(parts[2]),Double.parseDouble(parts[3]));
        }
    }

    public void scale(double coef){
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "";
    }

    @Override
    public int compareTo(Shape o) {
        return Double.compare(this.calculateArea(),o.calculateArea());
    }
}
class Circle extends Shape{
    double radius;

    public Circle(Integer shape, String id, double radius) {
        super(shape, id);
        this.radius=radius;
    }
    public double calculateArea(){
        return radius*radius*Math.PI;
    }
    public double calculatePerimeter(){
        return 2*radius*Math.PI;
    }
    public void scale(double coef){
        this.radius*=coef;
    }
    @Override
    public String toString() {
        return String.format("Circle -> Radius: %.2f Area: %.2f Perimeter: %.2f", radius,calculateArea(),calculatePerimeter());
    }
}
class Square extends Shape{
    double a;
    public Square(Integer shape, String id, double a) {
        super(shape, id);
        this.a=a;
    }
    public double calculateArea(){
        return a*a;
    }
    public double calculatePerimeter(){
        return 4*a;
    }
    public void scale(double coef){
        this.a*=coef;
    }
    @Override
    public String toString() {
        return String.format("Square: -> Side: %.2f Area: %.2f Perimeter: %.2f", a,calculateArea(),calculatePerimeter());
    }

}
class Rectangle extends Shape{
    double a;
    double b;
    public Rectangle(Integer shape, String id, double a, double b) {
        super(shape, id);
        this.a=a;
        this.b=b;
    }
    public double calculateArea(){
        return a*b;
    }
    public double calculatePerimeter(){
        return (2*a)+(2*b);
    }
    public void scale(double coef){
        this.a*=coef;
        this.b*=coef;
    }
    @Override
    public String toString() {
        return String.format("Rectangle: -> Sides: %.2f, %.2f Area: %.2f Perimeter: %.2f", a,b,calculateArea(),calculatePerimeter());
    }
}

class Canvas {
    List<Shape> shapes;
    Map<String, List<Shape>> shapesByUser;

    public Canvas() {
        this.shapes = new ArrayList<>();
        this.shapesByUser=new LinkedHashMap<>();
    }

    public void readShapes(InputStream is) throws InvalidDimensionException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is));
        String line;
        try {
            while ((line = bufferedReader.readLine()) != null) {
                try {
                    shapes.add(Shape.createShape(line));
                } catch (InvalidIDException e) {
                    System.out.println(e.getMessage());
                } catch (InvalidDimensionException e) {
                    throw e;
                }
            }
        } catch (IOException e) {
            e.getMessage();
        }
    }

    public void scaleShapes(String userID, double coef){
        shapes.stream().filter(s->s.getId().equals(userID)).forEach(s->s.scale(coef));
    }

    //nesto sortiranjeto ne e ok
    void printAllShapes (OutputStream os){
        PrintWriter printWriter=new PrintWriter(os);
        shapes.stream().sorted().forEach(s->printWriter.println(s));
        printWriter.flush();
    }

    void printByUserId(OutputStream os){
        PrintWriter printWriter=new PrintWriter(os);
        shapesByUser = shapes.stream().collect(Collectors.groupingBy(
                s->s.getId(),
                Collectors.toList()
        ));

        //sortiranje na korisnicite po broj na formi, pa potoa po suma na plostina na formite
        shapesByUser = shapesByUser.entrySet().stream()
                .sorted(Comparator.comparingInt((Map.Entry<String,List<Shape>> e)->e.getValue().size()).reversed()
                        .thenComparing(e->e.getValue().stream().mapToDouble(Shape::calculateArea).sum()))
                .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (a,b)->a,
                LinkedHashMap::new));

        //sortiranje na formite po perimetar
        shapesByUser= shapesByUser.entrySet()
                .stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e->e.getValue().stream()
                                .sorted(Comparator.comparing(Shape::calculatePerimeter))
                                .collect(Collectors.toList()),
                        (a,b)->a,
                        LinkedHashMap::new
                ));


        shapesByUser.entrySet().stream().forEach(e-> {
            printWriter.println(String.format("Shapes of user: %s", e.getKey()));
            e.getValue().stream().forEach(v->printWriter.println(v));
        });

        printWriter.flush();
    }

    public void statistics(OutputStream os){
        DoubleSummaryStatistics doubleSummaryStatistics=shapes.stream().mapToDouble(Shape::calculateArea).summaryStatistics();
        PrintWriter printWriter=new PrintWriter(os);
        printWriter.println("count: "+doubleSummaryStatistics.getCount());
        printWriter.println(String.format("sum: %.2f",doubleSummaryStatistics.getSum()));
        printWriter.println(String.format("min: %.2f",doubleSummaryStatistics.getMin()));
        printWriter.println(String.format("average: %.2f",doubleSummaryStatistics.getAverage()));
        printWriter.println(String.format("max: %.2f",doubleSummaryStatistics.getMax()));
        printWriter.flush();
    }


}

public class CanvasTest {

    public static void main(String[] args) {
        Canvas canvas = new Canvas();

        System.out.println("READ SHAPES AND EXCEPTIONS TESTING");
        try {
            canvas.readShapes(System.in);
        } catch (InvalidDimensionException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("BEFORE SCALING");
        canvas.printAllShapes(System.out);
        canvas.scaleShapes("123456", 1.5);
        System.out.println("AFTER SCALING");
        canvas.printAllShapes(System.out);

        System.out.println("PRINT BY USER ID TESTING");
        canvas.printByUserId(System.out);

        System.out.println("PRINT STATISTICS");
        canvas.statistics(System.out);
    }
}