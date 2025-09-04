package aud9;

import java.util.Collection;

public class CountOccurencesTest {

    public static int count(Collection<Collection<String>> c, String str){
        return (int) c.stream()
                .flatMap(col->col.stream())
                .filter(string -> string.equalsIgnoreCase(str))
                .count();
    }
    public static void main(String[] args) {

    }
}
