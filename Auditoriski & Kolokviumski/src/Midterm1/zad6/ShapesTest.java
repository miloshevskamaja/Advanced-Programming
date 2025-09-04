package Midterm1.zad6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

enum Color {
    RED, GREEN, BLUE
}

interface Scalable{
    void scale(float scaleFactor);
}
interface Stackable{
    float weight();
}

class Shape implements Stackable,Scalable, Comparable<Shape>{
    String id;
    Color color;

    public Shape(String id, Color color) {
        this.id = id;
        this.color = color;
    }

    public String getId() {
        return id;
    }

    @Override
    public void scale(float scaleFactor) {

    }

    @Override
    public float weight() {
        return 0;
    }
    @Override
    public int compareTo(Shape o) {
        return Float.compare(o.weight(),this.weight());
    }
}
class Circle extends Shape implements Stackable,Scalable{
    float radius;

    public Circle(String id, Color color,float radius) {
        super(id,color);
        this.radius = radius;
    }

    @Override
    public void scale(float scaleFactor) {
        this.radius=radius*scaleFactor;
    }

    @Override
    public float weight() {
        return (float) (radius*radius*Math.PI);
    }



    @Override
    public String toString() {
        return String.format("C: %-5s %10s %10.2f",id,color,weight());
    }
}
class Rectangle extends Shape implements Stackable,Scalable{
    float a;
    float b;

    public Rectangle(String id, Color color, float a, float b) {
        super(id, color);
        this.a=a;
        this.b=b;
    }

    @Override
    public void scale(float scaleFactor) {
        this.a=a*scaleFactor;
        this.b=b*scaleFactor;
    }

    @Override
    public float weight() {
        return a*b;
    }

    @Override
    public String toString() {
        return String.format("R: %-5s %10s %10.2f",id,color,weight());
    }
}
class Canvas {
    List<Shape> shapes;

    public Canvas() {
        this.shapes=new ArrayList<>();
    }
    public void add(String id, Color color, float radius){
        shapes.add(new Circle(id,color,radius));
        shapes=shapes.stream().sorted().collect(Collectors.toList());
    }
    public void add(String id, Color color, float width, float height){
        shapes.add(new Rectangle(id,color,width,height));
        shapes=shapes.stream().sorted().collect(Collectors.toList());

    }
    public void scale(String id, float scaleFactor){
        Shape shape=shapes.stream().filter(s->s.getId().equals(id)).findFirst().get();
        shape.scale(scaleFactor);
        shapes=shapes.stream().sorted().collect(Collectors.toList());

    }

    @Override
    public String toString() {
        StringBuilder sb=new StringBuilder();
         shapes.stream().forEach(s->sb.append(s.toString()+"\n"));
         return sb.toString();
    }
}

public class ShapesTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Canvas canvas = new Canvas();
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            int type = Integer.parseInt(parts[0]);
            String id = parts[1];
            if (type == 1) {
                Color color = Color.valueOf(parts[2]);
                float radius = Float.parseFloat(parts[3]);
                canvas.add(id, color, radius);
            } else if (type == 2) {
                Color color = Color.valueOf(parts[2]);
                float width = Float.parseFloat(parts[3]);
                float height = Float.parseFloat(parts[4]);
                canvas.add(id, color, width, height);
            } else if (type == 3) {
                float scaleFactor = Float.parseFloat(parts[2]);
                System.out.println("ORIGNAL:");
                System.out.print(canvas);
                canvas.scale(id, scaleFactor);
                System.out.printf("AFTER SCALING: %s %.2f\n", id, scaleFactor);
                System.out.print(canvas);
            }

        }
    }
}

