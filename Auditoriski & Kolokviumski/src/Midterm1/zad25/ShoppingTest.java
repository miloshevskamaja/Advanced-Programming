package Midterm1.zad25;

import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class InvalidOperationException extends Exception{
    public InvalidOperationException(String msg) {
        super(msg);
    }
}
class Item implements Comparable<Item>{
    String item;
    String productId;
    String productName;
    Integer productPrice;

    public Item(String item, String productId, String productName, Integer productPrice) {
        this.item = item;
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
    }
    public double calculatePrice(){
        return 0.0;
    }
    public double calculateDiscount(){
        return (calculatePrice()*10)/100.0;
    }

    public String getProductId() {
        return productId;
    }

    @Override
    public int compareTo(Item o) {
        return Double.compare(o.calculatePrice(),this.calculatePrice());
    }
}

class PSItem extends Item{
    double quantity;

    public PSItem(String item, String productId, String productName, Integer productPrice,double quantity) {
        super(item, productId, productName, productPrice);
        this.quantity=quantity;
    }

    public double calculatePrice(){
        return (quantity*0.001)*productPrice;
    }

}

class WSItem extends Item{
    int quantity;

    public WSItem(String item, String productId, String productName, Integer productPrice, int quantity) {
        super(item, productId, productName, productPrice);
        this.quantity=quantity;
    }
    public double calculatePrice(){
        return quantity*productPrice;
    }
}


class ShoppingCart{
    List<Item> items;

    public ShoppingCart() {
        this.items = new ArrayList<>();
    }
    public void addItem(String itemData) throws InvalidOperationException {
        Item newItem;
        String[] parts = itemData.split(";");
        String item = parts[0];
        if(parts[4].equals("0"))
            throw new InvalidOperationException(String.format("The quantity of the product with id %s can not be 0.",parts[1]));
        if(item.equals("PS")){
            newItem=new PSItem(item, parts[1],parts[2],Integer.parseInt(parts[3]),Double.parseDouble(parts[4]));
        }else{
            newItem=new WSItem(item, parts[1],parts[2],Integer.parseInt(parts[3]),Integer.parseInt(parts[4]));
        }
        items.add(newItem);
    }
    public void printShoppingCart(OutputStream os){
        PrintWriter printWriter=new PrintWriter(os);
        items.stream().sorted().forEach(i->printWriter.println(String.format("%s - %.2f",i.getProductId(),i.calculatePrice())));
        printWriter.flush();
    }
    public void blackFridayOffer(List<Integer> discountItems, OutputStream os) throws InvalidOperationException{
        PrintWriter printWriter=new PrintWriter(os);
        if(discountItems.isEmpty())
            throw new InvalidOperationException("There are no products with discount.");
        items.stream().filter(i->discountItems.contains(Integer.parseInt(i.getProductId()))).forEach(i->printWriter.println(String.format("%s - %.2f",i.getProductId(),i.calculateDiscount())));
        printWriter.flush();
    }
}

public class ShoppingTest {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();

        int items = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < items; i++) {
            try {
                cart.addItem(sc.nextLine());
            } catch (InvalidOperationException e) {
                System.out.println(e.getMessage());
            }
        }

        List<Integer> discountItems = new ArrayList<>();
        int discountItemsCount = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < discountItemsCount; i++) {
            discountItems.add(Integer.parseInt(sc.nextLine()));
        }

        int testCase = Integer.parseInt(sc.nextLine());
        if (testCase == 1) {
            cart.printShoppingCart(System.out);
        } else if (testCase == 2) {
            try {
                cart.blackFridayOffer(discountItems, System.out);
            } catch (InvalidOperationException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Invalid test case");
        }
    }
}