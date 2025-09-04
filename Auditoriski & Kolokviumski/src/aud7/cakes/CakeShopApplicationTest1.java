package aud7.cakes;


import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Order implements Comparable<Order> {
    private int orderId;
    private List<Item> itemList;

    public Order() {
    }

    public Order(int orderId, List<Item> itemList) {
        this.orderId = orderId;
        this.itemList = itemList;
    }

    public Order(int orderId) {
        this.orderId = orderId;
        this.itemList=new ArrayList<>();
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public List<Item> getItemList() {
        return itemList;
    }

    @Override
    public String toString() {
        return orderId + " "+ itemList.size();
    }

    public static Order create(String line){
        String[] parts=line.split("\\s+");
        int id=Integer.parseInt(parts[0]);

        List<Item> items=new ArrayList<>();
        Arrays.stream(parts)
                .skip(1)
                .forEach(i->{
                    if(Character.isAlphabetic(i.charAt(0)))
                        items.add(new Item(i));
                    else
                        items.get(items.size()-1).setItemPrice(Integer.parseInt(i));

                });

        return new Order(id,items);
    }

    @Override
    public int compareTo(Order o) {
        return Integer.compare(this.itemList.size(),o.itemList.size());
    }
}
class Item{
    private String itemName;
    private int itemPrice;

    public Item(String itemName, int itemPrice) {
        this.itemName = itemName;
        this.itemPrice=itemPrice;
    }
    public Item(String itemName) {
        this.itemName = itemName;

    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(int itemPrice) {
        this.itemPrice = itemPrice;
    }

    @Override
    public String toString() {
        return "Item{" +
                "itemName='" + itemName + '\'' +
                ", itemPrice=" + itemPrice +
                '}';
    }
}

class CakeShopApplication{
    private List<Order> orders;
    public CakeShopApplication() {
        this.orders=new ArrayList<>();
    }
    public int readCakeOrders(InputStream inputStream){
        BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(inputStream));
        orders= bufferedReader.lines().
                map(line-> Order.create(line))
                .collect(Collectors.toList());

        return orders.stream().mapToInt(orders->orders.getItemList().size()).sum();




    }
    public void printLongestOrder(OutputStream outputStream){
        PrintWriter printWriter=new PrintWriter(outputStream);

        Order longest = orders.stream().max(Comparator.naturalOrder()).orElseGet(Order::new);
        printWriter.println(longest);
       // printWriter.write(longest.toString());
        printWriter.flush();
    }
}

public class CakeShopApplicationTest1 {
    public static void main(String[] args) {
        CakeShopApplication cakeShopApplication= new CakeShopApplication();

        System.out.println("READING FROM INPUT STREAM");
        System.out.println(cakeShopApplication.readCakeOrders(System.in));

        System.out.println("PRINTING LARGEST ORDER TO OUTPUT STREAM");
        cakeShopApplication.printLongestOrder(System.out);
    }
}
