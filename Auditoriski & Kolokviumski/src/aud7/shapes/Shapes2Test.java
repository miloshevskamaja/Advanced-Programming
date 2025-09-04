package aud7.shapes;


import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

enum Type{
    C,S
}
class IrregularCanvasException extends Exception{
    public IrregularCanvasException(String id, double area) {
        super(String.format("Canvas %s has a shape with area larger than %.2f",id,area));
    }
}
class Shape {
    protected int size;
    protected Type type;


    public Shape(int size, Type type) {
        this.size = size;
        this.type = type;
    }


    public double calculateArea(){
        return 0.0;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public Type getType() {
        return type;
    }
}

class Circle extends Shape {
    public Circle(int size) {
        super(size, Type.C);
    }

    @Override
    public double calculateArea() {
        return size * size * Math.PI;
    }
}

class Square extends Shape {
    public Square(int size) {
        super(size,Type.S);
    }

    @Override
    public double calculateArea() {
        return (double) size * size;
    }
}

class Canva implements Comparable<Canva>{
    private String id;
    private List<Shape> shapes;

    public Canva(String id, List<Shape> shapes) {
        this.id = id;
        this.shapes = shapes;
    }

    public String getId() {
        return id;
    }

    /*public static Canva createCanva(String line, double maxSize) throws IrregularCanvasException {
        String[] parts = line.split("\\s+");
        String newId=parts[0];

        List<Shape> shapeList=new ArrayList<>();

        Arrays.stream(parts).skip(1)
                .forEach(i->{
                     if(i.equals("S"))
                         shapeList.add(new Square(0));
                     else if (i.equals("C"))
                         shapeList.add(new Circle(0));
                     else shapeList.get(shapeList.size()-1).setSize(Integer.parseInt(i));
                });
        Canva c =  new Canva(newId,shapeList);
        if (c.isBigger(maxSize))
            throw new IrregularCanvasException(c.getId(),maxSize);
        else
            return c;
    }*/

    public static Canva createCanva(String line, double maxSize) throws IrregularCanvasException {
        String[] parts = line.split("\\s+");
        String newId = parts[0];

        List<Shape> shapeList = new ArrayList<>();

        // итерираме по парови: (тип, големина)
        for (int i = 1; i < parts.length; i += 2) {
            String type = parts[i];
            int size = Integer.parseInt(parts[i + 1]);

            if (type.equals("S")) {
                shapeList.add(new Square(size));
            } else if (type.equals("C")) {
                shapeList.add(new Circle(size));
            }
        }

        Canva c = new Canva(newId, shapeList);
        if (c.isBigger(maxSize))
            throw new IrregularCanvasException(c.getId(), maxSize);
        return c;
    }

    public boolean isBigger(double size){
        for(Shape s : shapes){
            if(s.calculateArea()>size)
                return true;
        }
        return false;
    }

    public double sumOfAreas(){
        return shapes.stream().mapToDouble(i->i.calculateArea()).sum();
    }

    @Override
    public int compareTo(Canva o) {
        return Double.compare(this.sumOfAreas(),o.sumOfAreas());
    }

    public int getAllCircles(){
        return (int) shapes.stream().filter(Objects::nonNull).filter(s->s.type.equals(Type.C)).count();
    }
    public int getAllSquares(){
        return (int) shapes.stream().filter(Objects::nonNull).filter(s->s.type.equals(Type.S)).count();

    }

    @Override
    public String toString() {
        DoubleSummaryStatistics doubleSummaryStatistics=shapes.stream().mapToDouble(Shape::calculateArea).summaryStatistics();
        return String.format("%s %d %d %d %.2f %.2f %.2f", id, shapes.size(), getAllCircles(),getAllSquares(),doubleSummaryStatistics.getMin(), doubleSummaryStatistics.getMax(), doubleSummaryStatistics.getAverage());
    }
}

class ShapesApplication {
    private List<Canva> canvas;
    private double maxArea;

    public ShapesApplication(double maxArea) {
        this.maxArea = maxArea;
    }

    public void readCanvases(InputStream inputStream) {
        BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(inputStream));

        canvas = bufferedReader.lines().map(l -> {
            try {
                return Canva.createCanva(l, maxArea);
            } catch (IrregularCanvasException e) {
                System.out.println(e.getMessage());
                return null;
            }
        }).collect(Collectors.toList());

        canvas=canvas.stream().filter(Objects::nonNull).collect(Collectors.toList());
    }

    public void printCanvases(OutputStream os){
        PrintWriter pw=new PrintWriter(os);
        canvas.stream().sorted(Comparator.reverseOrder()).forEach(c->pw.println(c));

        pw.flush();
    }
}

public class Shapes2Test {

    public static void main(String[] args) {

        ShapesApplication shapesApplication = new ShapesApplication(10000);

        System.out.println("===READING CANVASES AND SHAPES FROM INPUT STREAM===");
        shapesApplication.readCanvases(System.in);

        System.out.println("===PRINTING SORTED CANVASES TO OUTPUT STREAM===");
        shapesApplication.printCanvases(System.out);


    }
}