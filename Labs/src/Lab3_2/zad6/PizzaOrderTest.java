package Lab3_2.zad6;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

class InvalidPizzaTypeException extends Exception{
    public InvalidPizzaTypeException() {
    }
}
class InvalidExtraTypeException extends Exception{
    public InvalidExtraTypeException() {
    }
}
class ItemOutOfStockException extends Exception{
    public ItemOutOfStockException(Item item) {
    }
}
class EmptyOrder extends Exception{
    public EmptyOrder() {
    }
}
class OrderLockedException extends Exception{
    public OrderLockedException() {
    }
}

interface Item{
    int getPrice();
    String getType();
}

class PizzaItem implements Item{
    private String pizzaType;
    private int price;

    public PizzaItem(String pizzaType) throws InvalidPizzaTypeException {
        if(pizzaType.equals("Standard") || pizzaType.equals("Pepperoni") || pizzaType.equals("Vegetarian")) {
            this.pizzaType = pizzaType;
            setPrice(pizzaType);
        }
        else throw new InvalidPizzaTypeException();
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public String getType() {
        return pizzaType;
    }
    public void setPrice(String typePizza){
        if(typePizza.equals("Pepperoni"))
            this.price=12;
        else if (typePizza.equals("Standard"))
            this.price=10;
        else
            this.price=8;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        PizzaItem pizzaItem = (PizzaItem) object;
        return price == pizzaItem.price && Objects.equals(pizzaType, pizzaItem.pizzaType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pizzaType, price);
    }
}
class ExtraItem implements Item{
    private String extraType;
    private int price;

    public ExtraItem(String extraType) throws InvalidExtraTypeException {
        if(extraType.equals("Coke") || extraType.equals("Ketchup")) {
            this.extraType = extraType;
            setPrice(extraType);
        }
        else throw new InvalidExtraTypeException();
    }

    @Override
    public int getPrice() {
        return price;
    }

    public void setPrice(String typeExtra){
        if(typeExtra.equals("Ketchup"))
            this.price=3;
        else
            this.price=5;
    }

    @Override
    public String getType() {
        return extraType;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        ExtraItem extraItem = (ExtraItem) object;
        return price == extraItem.price && Objects.equals(extraType, extraItem.extraType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(extraType, price);
    }
}

class Product{
    private Item item;
    private int count;

    public Product(Item item, int count) {
        this.item = item;
        this.count = count;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}

class Order{
    List<Product> itemList;
    boolean locker;

    public Order() {
        this.itemList = new ArrayList<>();
        this.locker=false;
    }
    public void addItem(Item item, int count) throws ItemOutOfStockException, OrderLockedException {
        if(locker){
            throw new OrderLockedException();
        }
        if(count>10)
            throw new ItemOutOfStockException(item);

        for(Product p:itemList){
            if(p.getItem().equals(item)){
                p.setItem(item);
                p.setCount(count);
                return;
            }
        }
        itemList.add(new Product(item,count));
    }
    public int getPrice(){
        int sum=0;
        for(Product i:itemList)
            sum+=(i.getItem().getPrice() * i.getCount());

        return sum;
    }
    public String displayOrder(){
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<itemList.size();i++){
            sb.append(String.format("%3d.",i+1));
            sb.append(String.format("%-15s", itemList.get(i).getItem().getType()));
            sb.append(String.format("x%2d", itemList.get(i).getCount()));
            sb.append(String.format("%5d$\n",(itemList.get(i).getItem().getPrice()*itemList.get(i).getCount())));
        }
        sb.append(String.format("%-22s%5d$","Total:",getPrice()));
        return sb.toString();
    }

    public void removeItem(int idx) throws OrderLockedException {
        if(locker){
            throw new OrderLockedException();
        }
        if(idx<0 || idx>itemList.size())
            throw new ArrayIndexOutOfBoundsException();
        this.itemList.remove(idx);
    }
    public void lock() throws EmptyOrder {
        if(!itemList.isEmpty()){
            locker=true;
        }
        else throw new EmptyOrder();
    }
}
public class PizzaOrderTest {

    public static void main(String[] args) {
        Scanner jin = new Scanner(System.in);
        int k = jin.nextInt();
        if (k == 0) { //test Item
            try {
                String type = jin.next();
                String name = jin.next();
                Item item = null;
                if (type.equals("Pizza")) item = new PizzaItem(name);
                else item = new ExtraItem(name);
                System.out.println(item.getPrice());
            } catch (Exception e) {
                System.out.println(e.getClass().getSimpleName());
            }
        }
        if (k == 1) { // test simple order
            Order order = new Order();
            while (true) {
                try {
                    String type = jin.next();
                    String name = jin.next();
                    Item item = null;
                    if (type.equals("Pizza")) item = new PizzaItem(name);
                    else item = new ExtraItem(name);
                    if (!jin.hasNextInt()) break;
                    order.addItem(item, jin.nextInt());
                } catch (Exception e) {
                    System.out.println(e.getClass().getSimpleName());
                }
            }
            jin.next();
            System.out.println(order.getPrice());
            System.out.println(order.displayOrder());
            while (true) {
                try {
                    String type = jin.next();
                    String name = jin.next();
                    Item item = null;
                    if (type.equals("Pizza")) item = new PizzaItem(name);
                    else item = new ExtraItem(name);
                    if (!jin.hasNextInt()) break;
                    order.addItem(item, jin.nextInt());
                } catch (Exception e) {
                    System.out.println(e.getClass().getSimpleName());
                }
            }
            System.out.println(order.getPrice());
            System.out.println(order.displayOrder());
        }
        if (k == 2) { // test order with removing
            Order order = new Order();
            while (true) {
                try {
                    String type = jin.next();
                    String name = jin.next();
                    Item item = null;
                    if (type.equals("Pizza")) item = new PizzaItem(name);
                    else item = new ExtraItem(name);
                    if (!jin.hasNextInt()) break;
                    order.addItem(item, jin.nextInt());
                } catch (Exception e) {
                    System.out.println(e.getClass().getSimpleName());
                }
            }
            jin.next();
            System.out.println(order.getPrice());
            System.out.println(order.displayOrder());
            while (jin.hasNextInt()) {
                try {
                    int idx = jin.nextInt();
                    order.removeItem(idx);
                } catch (Exception e) {
                    System.out.println(e.getClass().getSimpleName());
                }
            }
            System.out.println(order.getPrice());
            System.out.println(order.displayOrder());
        }
        if (k == 3) { //test locking & exceptions
            Order order = new Order();
            try {
                order.lock();
            } catch (Exception e) {
                System.out.println(e.getClass().getSimpleName());
            }
            try {
                order.addItem(new ExtraItem("Coke"), 1);
            } catch (Exception e) {
                System.out.println(e.getClass().getSimpleName());
            }
            try {
                order.lock();
            } catch (Exception e) {
                System.out.println(e.getClass().getSimpleName());
            }
            try {
                order.removeItem(0);
            } catch (Exception e) {
                System.out.println(e.getClass().getSimpleName());
            }
        }
    }

}