package aud5.arraylist;

import java.util.ArrayList;
import java.util.List;

public class ArrayListTest {
    public static void main(String[] args) {
        List<Integer> integerList = new ArrayList<>();
        List<String> stringList = new ArrayList<>(100);
        integerList.add(4);
        integerList.add(7);
        integerList.add(5);
        integerList.add(10);
        integerList.add(7);
        stringList.add("M");

        System.out.println(integerList);
        System.out.println(stringList);

        System.out.println(integerList.size());
        System.out.println(integerList.get(1));

        System.out.println(integerList.contains(5));
        System.out.println(integerList.contains(100));

        System.out.println(integerList.indexOf(7)); //if the element doesn't exist in the list, it returns -1
        System.out.println(integerList.lastIndexOf(7));

        System.out.println(integerList.removeIf(i -> i>5));
        System.out.println(integerList);
    }
}
