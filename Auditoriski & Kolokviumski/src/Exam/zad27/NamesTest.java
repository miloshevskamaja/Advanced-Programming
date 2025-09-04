package Exam.zad27;

import java.util.*;
import java.util.stream.Collectors;

class Names{
    Map<String,Integer> namesMap;
    Set<Character> unique;

    public Names() {
        this.namesMap=new TreeMap<>();
        this.unique=new HashSet<>();
    }

    public void addName(String name){
        if(namesMap.containsKey(name)){
            int current = namesMap.get(name);
            namesMap.put(name,current+1);
        }else{
            namesMap.put(name,1);
        }
    }

    public int getUnique(String name){
        char[] chars = name.toLowerCase().toCharArray();
        unique.clear();
        for(int i=0;i<chars.length;i++){
            unique.add(chars[i]);
        }
        return unique.size();

    }

    public void printN(int n){
        namesMap.entrySet().stream().filter(e->e.getValue()>=n).forEach(e->
            System.out.println(String.format("%s (%d) %d", e.getKey(),e.getValue(),getUnique(e.getKey())))
        );
    }

    public String findName(int len, int x){
        List<String> names = namesMap.entrySet().stream().filter(e->e.getKey().length()<len).map(e->e.getKey()).collect(Collectors.toList());
            String name;
            if(x<=names.size()){
                name =names.get(x);
            } else{
                int num=x/names.size();
                int index = x - (num * names.size());
                name=names.get(index);
            }
       return name;
    }
}

public class NamesTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        Names names = new Names();
        for (int i = 0; i < n; ++i) {
            String name = scanner.nextLine();
            names.addName(name);
        }
        n = scanner.nextInt();
        System.out.printf("===== PRINT NAMES APPEARING AT LEAST %d TIMES =====\n", n);
        names.printN(n);
        System.out.println("===== FIND NAME =====");
        int len = scanner.nextInt();
        int index = scanner.nextInt();
        System.out.println(names.findName(len, index));
        scanner.close();

    }
}

// vashiot kod ovde