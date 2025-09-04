package aud5.oldest;

import java.io.*;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class OldestPersonTest {

    public static List<Person> readData(InputStream inputStream){
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

        return bufferedReader.lines()
                .map(line -> new Person(line))
                .collect(Collectors.toList());
    }


    public static void main(String[] args) {
        File file = new File("D:\\III\\Advanced Programming\\Auditoriski\\src\\aud5\\files\\people.txt");

        try {
            List<Person> people = readData(new FileInputStream(file));

            //first way
            //sort automatically uses compareTo
            Collections.sort(people);
            System.out.println(people.get(people.size() -1));

            //second way
            //Comparator.naturalOrder() automatically uses compareTo
            if(people.stream().max(Comparator.naturalOrder()).isPresent()) {
                System.out.println(people.stream().max(Comparator.naturalOrder()).get());
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }
}
