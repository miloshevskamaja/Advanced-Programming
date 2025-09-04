package aud7.cakes2;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

class CakeShopApplication{

    private List<Order> orders;
    private int minOrderItems;
    public CakeShopApplication() {
        this.orders=new ArrayList<>();
    }
    public CakeShopApplication(int minOrderItems){
        this.minOrderItems=minOrderItems;
        this.orders=new ArrayList<>();


    }

    public void readCakeOrders(InputStream inputStream){
        BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(inputStream));
        orders= bufferedReader.lines().
                map(line-> {
                    try {
                        return Order.create(line,minOrderItems);
                    } catch (InvalidOrderException e) {
                        System.out.println(e.getMessage());
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());



    }

    public void printAllOrders(PrintStream out) {
        PrintWriter printWriter = new PrintWriter(out);
        orders.stream().sorted(Comparator.reverseOrder()).forEach(o->printWriter.println(o.toString()));
        printWriter.flush();
    }
}



public class CakeShopApplicationTest2 {
    public static void main(String[] args) {
        CakeShopApplication cakeShopApplication=new CakeShopApplication();
        System.out.println("READING FROM INPUT STREAM");
        cakeShopApplication.readCakeOrders(System.in);

        System.out.println("PRINTING TO OUTPUT STREAM");
        cakeShopApplication.printAllOrders(System.out);
    }
}
