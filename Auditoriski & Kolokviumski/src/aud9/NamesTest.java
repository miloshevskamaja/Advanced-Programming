package aud9;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.*;

public class NamesTest {

    public static Map<String,Integer> createFromFile(String path) throws FileNotFoundException {
        Map<String,Integer> result=new HashMap<>();
        InputStream is=new FileInputStream(path);

        Scanner sc=new Scanner(is);
        while(sc.hasNext()){
            String line=sc.nextLine();
            String [] parts=line.split("\\s+");
            String name=parts[0];
            Integer frequency=Integer.parseInt(parts[1]);
            result.put(name,frequency);
        }
        return result;
    }

    public static void main(String[] args) throws FileNotFoundException {
        Map<String,Integer> boyNamesMap = createFromFile("D:\\III\\Advanced Programming\\Auditoriski\\src\\aud9\\boysnames.txt");
        Map<String,Integer> girlsNamesMap = createFromFile("D:\\III\\Advanced Programming\\Auditoriski\\src\\aud9\\girlsnames.txt");

        Set<String> allNames = new HashSet<>();
        allNames.addAll(boyNamesMap.keySet());
        allNames.addAll(girlsNamesMap.keySet());

        //+baranje da se ispecatat unisex iminjata vo opagjachki redosled spored VREDNOSTA

        Map<String,Integer> unisexNames= new HashMap<>();

        allNames.stream()
                .filter(name -> boyNamesMap.containsKey(name) && girlsNamesMap.containsKey(name))
                //.forEach(name -> System.out.println(String.format("%s : Male %d Female %d Total %d",name,boyNamesMap.get(name), girlsNamesMap.get(name),boyNamesMap.get(name)+girlsNamesMap.get(name))));
                .forEach(name->unisexNames.put(name,boyNamesMap.get(name)+girlsNamesMap.get(name)));


        unisexNames.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .forEach(entry -> System.out.println(String.format("%s : %d",entry.getKey(), entry.getValue())));


    }
}
