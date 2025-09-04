package Exam.zad35;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

class Item implements Comparable<Item>{
    String item;
    Integer price;

    public Item(String item, Integer price) {
        this.item = item;
        this.price = price;
    }

    @Override
    public int compareTo(Item o) {
        return Integer.compare(o.price,this.price);
    }

    @Override
    public String toString() {
        return item+" "+price;
    }

    public String getItem() {
        return item;
    }

    public Integer getPrice() {
        return price;
    }
}

class OnlinePayments{
    Map<String, List<Item>> studentsItems;

    public OnlinePayments() {
        this.studentsItems=new HashMap<>();
    }

    public int getTotalPrice(String index){
        List<Item> items =studentsItems.get(index);
        return items.stream().mapToInt(Item::getPrice).sum();
    }
    public int getFee(String index){
        double fee1= getTotalPrice(index) * 1.14 / 100;
        int fee=(int)Math.round(fee1);
        if(fee>300)
            fee=300;
        if(fee<3)
            fee=3;
        return fee;
    }

    public void readItems (InputStream is){
        BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(is));
        bufferedReader.lines().forEach(l->{
            String[] parts = l.split(";");
            Item item=new Item(parts[1],Integer.parseInt(parts[2]));
            studentsItems.putIfAbsent(parts[0],new ArrayList<>());
            studentsItems.get(parts[0]).add(item);
        });
    }
    public void printStudentReport (String index, OutputStream os){
        PrintWriter printWriter=new PrintWriter(os);
        if(!studentsItems.containsKey(index))
            printWriter.println(String.format("Student %s not found!",index));
        else {
            printWriter.print(String.format("Student: %s Net: %d Fee: %d Total: %d\n", index, getTotalPrice(index), getFee(index), getTotalPrice(index) + getFee(index)));
            printWriter.println("Items:");
            List<Item> items=studentsItems.get(index).stream().sorted().collect(Collectors.toList());
            int counter=1;
            for(Item i:items){
                printWriter.println(counter+". "+i.toString());
                counter++;
            }
        }
        printWriter.flush();
    }
}

public class OnlinePaymentsTest {
    public static void main(String[] args) {
        OnlinePayments onlinePayments = new OnlinePayments();

        onlinePayments.readItems(System.in);

       IntStream.range(151020, 151025).mapToObj(String::valueOf).forEach(id -> onlinePayments.printStudentReport(id, System.out));
    }
}