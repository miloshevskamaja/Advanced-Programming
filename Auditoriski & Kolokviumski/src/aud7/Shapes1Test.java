package aud7;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Canva implements Comparable<Canva>{
    private String id;
    private List<Integer> sizes;

    public Canva() {
    }

    public Canva(String id, List<Integer> sizes) {
        this.id = id;
        this.sizes = sizes;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Integer> getSizes() {

        return sizes;
    }

    public void setSizes(List<Integer> sizes) {
        this.sizes = sizes;
    }
    public static Canva createCanva(String line){
        String[] parts=line.split("\\s+");
        String id=parts[0];
        List<Integer> list=new ArrayList<>();

        Arrays.stream(parts)
                .skip(1)
                .mapToInt(s-> Integer.parseInt(s))
                .forEach(s->list.add(s));

        return new Canva(id,list);
    }

    public int sumOfParameters(){
        return sizes.stream().mapToInt(s->s*4).sum();
    }

    @Override
    public int compareTo(Canva o) {
        return Integer.compare(this.sumOfParameters(),o.sumOfParameters());
    }

    @Override
    public String toString() {
        return id+" "+sizes.size()+" "+sumOfParameters();
    }
}

class ShapesApplication{
    private List<Canva> canvas;

    public ShapesApplication() {
    }
    public int readCanvases(InputStream inputStream){
        BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(inputStream));
        canvas = bufferedReader.lines()
                .map(line->Canva.createCanva(line))
                .collect(Collectors.toList());

        return canvas.stream()
                .mapToInt(c->c.getSizes().size())
                .sum();

    }
    public void printLargestCanvasTo(OutputStream outputStream){
        PrintWriter printWriter=new PrintWriter(outputStream);
        Canva largest = canvas.stream().max(Comparator.naturalOrder()).orElseGet(Canva::new);
        printWriter.println(largest);

        printWriter.flush();
    }
}

public class Shapes1Test {

    public static void main(String[] args) {
        ShapesApplication shapesApplication = new ShapesApplication();

        System.out.println("===READING SQUARES FROM INPUT STREAM===");
        System.out.println(shapesApplication.readCanvases(System.in));
        System.out.println("===PRINTING LARGEST CANVAS TO OUTPUT STREAM===");
        shapesApplication.printLargestCanvasTo(System.out);

    }
}