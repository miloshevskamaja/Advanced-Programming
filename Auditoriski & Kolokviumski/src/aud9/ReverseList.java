package aud9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ReverseList {

    public static <T> void reversePrint(Collection<T> collection){
        List<T> list = new ArrayList<>(collection);
        Collections.reverse(list);
        list.forEach(i-> System.out.println(i));
    }

    public static void main(String[] args) {
        List<Integer> ints=List.of(1,2,34,45,6,7,8,9,10);
        reversePrint(ints);
    }
}
