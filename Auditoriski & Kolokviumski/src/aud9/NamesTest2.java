package aud9;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.*;

public class NamesTest2 {
    public static Map<String,Integer> createFromFile(String path) throws FileNotFoundException {
        InputStream is=new FileInputStream(path);

        Map<String, Integer> result = new HashMap<>();
        Scanner sc=new Scanner(is);
        while(sc.hasNext()){
            String[] line= sc.nextLine().split("\\s+");
            String name=line[0];
            Integer freq=Integer.parseInt(line[1]);
            result.put(name,freq);
        }
        return result;
    }

    public static void main(String[] args) throws FileNotFoundException {
        Map<String, Integer> boysNames = createFromFile("D:\\III\\Advanced Programming\\Auditoriski\\src\\aud9\\boysnames.txt");
        Map<String, Integer> girlsNames = createFromFile("D:\\III\\Advanced Programming\\Auditoriski\\src\\aud9\\girlsnames.txt");

        Set<String> allNames = new HashSet<>();
        //System.out.println(boysNames.keySet());
        allNames.addAll(boysNames.keySet());
        allNames.addAll(girlsNames.keySet());


        allNames.stream()
                .filter(name->boysNames.containsKey(name) && girlsNames.containsKey(name))
                .forEach(name-> System.out.println(String.format("%s: Male %d, Female %d, Total %d", name, boysNames.get(name), girlsNames.get(name), boysNames.get(name)+girlsNames.get(name))));


        //+ da se ispecatat unisex iminja vo opagjacki redosled spored frekvencijata

        Map<String, Integer> uniSexNames = new HashMap<>();

        allNames.stream()
                .filter(name->boysNames.containsKey(name) && girlsNames.containsKey(name))
                .forEach(name-> uniSexNames.put(name, boysNames.get(name)+girlsNames.get(name)));

        uniSexNames.entrySet().stream()
                        .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                                .forEach(entry-> System.out.println(String.format("%s %d", entry.getKey(), entry.getValue())));

//        uniSexNames.entrySet().stream()
//                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
//                .forEach(entry -> System.out.println(String.format("%s: %d", entry.getKey(), entry.getValue())));

    }
}
