package Exam.zad3;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Discounts
 */
class Product{
    Long price;
    Long dicountPrice;

    public Product(Long price, Long dicountPrice) {
        this.price = price;
        this.dicountPrice = dicountPrice;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public Long getDicountPrice() {
        return dicountPrice;
    }

    public void setDicountPrice(Long dicountPrice) {
        this.dicountPrice = dicountPrice;
    }

    public int getDiscount(){
        return (int)(((price-dicountPrice)*100.0)/price);
    }
    public long getAbsoluteDiscount(){
        return price-dicountPrice;
    }
}
class Store{
    String name;
    List<Product> products;


    public Store(String name, List<Product> products) {
        this.name = name;
        this.products = products;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static Store createStore(String line){
        String[] parts = line.split("\\s+");
        String name = parts[0];



        List<Product> products = new ArrayList<>();

        for(int i=1;i<parts.length;i++){
            String[] without = parts[i].split(":");


            products.add(new Product(Long.parseLong(without[1]),Long.parseLong(without[0])));
        }
        return new Store(name,products);
    }
    public double getAverageDiscount(){
        return products.stream().mapToDouble(Product::getDiscount).average().getAsDouble();
    }
    public long getTotalDiscount(){
        return products.stream().mapToLong(p->(p.getPrice()-p.getDicountPrice())).sum();
    }

    @Override
    public String toString() {
        products=products.stream().sorted(Comparator.comparing(Product::getDiscount).thenComparing(Product::getAbsoluteDiscount).reversed()).collect(Collectors.toList());
        StringBuilder sb = new StringBuilder();
        sb.append(name);
        sb.append("\n");
        sb.append(String.format("Average discount: %.1f%%\n",getAverageDiscount()));
        sb.append(String.format("Total discount: %d", getTotalDiscount()));
        for(Product p:products){
            sb.append("\n");
            sb.append(String.format("%2d%% %d/%d",p.getDiscount(),p.getDicountPrice(),p.getPrice()));

        }
        return sb.toString();
    }
}
class Discounts{
    List<Store> stores;

    public Discounts() {
        this.stores=new ArrayList<>();
    }

    public int readStores(InputStream inputStream){
        BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(inputStream));

        stores = bufferedReader.lines().map(line-> Store.createStore(line)).collect(Collectors.toList());

        return stores.size();
    }

    public List<Store> byAverageDiscount(){
        return stores.stream().sorted(Comparator.comparing(Store::getAverageDiscount).thenComparing(Store::getName).reversed()).limit(3).collect(Collectors.toList());
    }
    public List<Store> byTotalDiscount(){
        return stores.stream().sorted(Comparator.comparing(Store::getTotalDiscount).thenComparing(Store::getName)).limit(3).collect(Collectors.toList());
    }
}
public class DiscountsTest {
    public static void main(String[] args) {
        Discounts discounts = new Discounts();
        int stores = discounts.readStores(System.in);
        System.out.println("Stores read: " + stores);
        System.out.println("=== By average discount ===");
        discounts.byAverageDiscount().forEach(System.out::println);
        System.out.println("=== By total discount ===");
        discounts.byTotalDiscount().forEach(System.out::println);
    }
}

// Vashiot kod ovde
