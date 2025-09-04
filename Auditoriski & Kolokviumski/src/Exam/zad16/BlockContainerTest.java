package Exam.zad16;

import java.util.*;
import java.util.stream.Collectors;

class Block<T>{
    int size;
}
class BlockContainer<T extends Comparable<T>>{
    int size;
    Map<Integer, Set<T>> map;

    public BlockContainer(int size) {
        this.size = size;
        this.map=new LinkedHashMap<>();
    }
    public void add(T a){
        int i=1;
        if(map.isEmpty()) {
            map.put(i, new TreeSet<>());
            map.get(i).add(a);
        }
        else {
            i= map.keySet().stream()
                    .mapToInt(m->m)
                    .max().getAsInt();

            if(map.get(i).size()<size){
                map.get(i).add(a);
            }else {
                map.put(i + 1, new TreeSet<>());
                map.get(i + 1).add(a);
            }
        }
    }
    public void remove(T a){
        int last = map.keySet().stream().mapToInt(m->m).max().getAsInt();
        map.get(last).remove(a);
        if(map.get(last).isEmpty())
            map.remove(last);
    }
    public void sort(){
        List<T> sorted = map.values()
                .stream()
                .flatMap(Set::stream)
                .sorted()
                .collect(Collectors.toList());

        map.clear();

        int index=0;
        int groupId=0;

        while(index< sorted.size()){
            Set<T> group = new LinkedHashSet<>();
            for(int i=0;i<size && index<sorted.size(); i++, index++ ){
                group.add(sorted.get(index));
            }
            map.put(groupId++,group);
        }

    }
    public String toString(){
        // ova e bez zapirka megju niv
//        StringBuilder sb = new StringBuilder();
//        map.entrySet().forEach(e->sb.append(e.getValue()));
//        return sb.toString();
        return map.values().stream()
                .map(Object::toString)
                .collect(Collectors.joining(","));
    }

}

public class BlockContainerTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int size = scanner.nextInt();
        BlockContainer<Integer> integerBC = new BlockContainer<Integer>(size);
        scanner.nextLine();
        Integer lastInteger = null;
        for(int i = 0; i < n; ++i) {
            int element = scanner.nextInt();
            lastInteger = element;
            integerBC.add(element);
        }
        System.out.println("+++++ Integer Block Container +++++");
        System.out.println(integerBC);
        System.out.println("+++++ Removing element +++++");
        integerBC.remove(lastInteger);
        System.out.println("+++++ Sorting container +++++");
        integerBC.sort();
        System.out.println(integerBC);
        BlockContainer<String> stringBC = new BlockContainer<String>(size);
        String lastString = null;
        for(int i = 0; i < n; ++i) {
            String element = scanner.next();
            lastString = element;
            stringBC.add(element);
        }
        System.out.println("+++++ String Block Container +++++");
        System.out.println(stringBC);
        System.out.println("+++++ Removing element +++++");
        stringBC.remove(lastString);
        System.out.println("+++++ Sorting container +++++");
        stringBC.sort();
        System.out.println(stringBC);
    }
}

// Вашиот код овде



