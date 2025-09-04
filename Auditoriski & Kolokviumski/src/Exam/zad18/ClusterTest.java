package Exam.zad18;

import java.util.*;
import java.util.stream.Collectors;

interface IDistance<T>{
    long getId();

    public double calcucateDistance(T point);
}

class Point2D implements IDistance<Point2D>{
    private long id;
    private float x;
    private float y;

    public Point2D(long id, float x, float y) {
        this.id = id;
        this.x = x;
        this.y = y;
    }

    public long getId() {
        return id;
    }

    @Override
    public double calcucateDistance(Point2D point) {
        return Math.sqrt(Math.pow((this.x-point.x),2)+Math.pow((this.y-point.y),2));
    }
}
class Cluster<T extends IDistance<T>>{
    List<T> list;

    public Cluster() {
        this.list = new ArrayList<>();
    }

    void addItem(T element){
        this.list.add(element);
    }
    public void near(long id, int top){
        T element = list.stream().filter(l->l.getId()==id).findFirst().get();
        Map<Double, Long> map = new HashMap<>();

        list.stream()
                .forEach(l->{
                    map.putIfAbsent(l.calcucateDistance(element), l.getId());
                });

        List<Double> finalList = map.entrySet().stream()
                .map(l->l.getKey())
                .sorted()
                .skip(1)
                .limit(top)
                .collect(Collectors.toList());

        for(int i=0;i<finalList.size();i++){

            System.out.println(String.format("%d. %d -> %.3f", i+1, map.get(finalList.get(i)), finalList.get(i)));
        }

    }
}
public class ClusterTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Cluster<Point2D> cluster = new Cluster<>();
        int n = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < n; ++i) {
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            long id = Long.parseLong(parts[0]);
            float x = Float.parseFloat(parts[1]);
            float y = Float.parseFloat(parts[2]);
            cluster.addItem(new Point2D(id, x, y));
        }
        int id = scanner.nextInt();
        int top = scanner.nextInt();
        cluster.near(id, top);
        scanner.close();
    }
}

// your code here