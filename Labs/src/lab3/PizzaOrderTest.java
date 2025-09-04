package lab3;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;


class InvalidExtraTypeException extends Exception{
    public InvalidExtraTypeException() {
    }
}
class InvalidPizzaTypeException extends Exception{
    public InvalidPizzaTypeException() {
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
class ExtraItem implements Item{
    private String typeExtra;
    private int price;
    public ExtraItem(String type) throws InvalidExtraTypeException {
        if(!(type.equals("Ketchup") || type.equals("Coke")))
            throw new InvalidExtraTypeException();

        this.typeExtra=type;
        setPrice(typeExtra);
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public String getType() {
        return this.typeExtra;
    }
    public void setPrice(String typeExtra){
        if(typeExtra.equals("Ketchup"))
            this.price=3;
        else
            this.price=5;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        ExtraItem extraItem = (ExtraItem) object;
        return Objects.equals(typeExtra, extraItem.typeExtra);
    }

    @Override
    public int hashCode() {
        return Objects.hash(typeExtra, price);
    }
}
class PizzaItem implements Item{
    private String typePizza;
    private int price;
    public PizzaItem(String type) throws InvalidPizzaTypeException {
        if(!(type.equals("Pepperoni") || type.equals("Standard") ||type.equals("Vegetarian")))
            throw new InvalidPizzaTypeException();

        this.typePizza=type;
        setPrice(typePizza);
    }
    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public String getType() {
        return this.typePizza;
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
        return price == pizzaItem.price && Objects.equals(typePizza, pizzaItem.typePizza);
    }

    @Override
    public int hashCode() {
        return Objects.hash(typePizza, price);
    }
}

class Order{
    private List<Product> itemList;
    private boolean locker;

    public Order() {
        itemList=new ArrayList<Product>();
        this.locker=false;
    }
    public void  addItem(Item item, int count) throws ItemOutOfStockException, OrderLockedException {
        if(count>10){
            throw  new ItemOutOfStockException(item);
        }
        if(locker){
            throw  new OrderLockedException();
        }
        for (Product p : itemList){
            if(p.getItem().equals(item)){
                p.setItem(item);
                p.setCount(count);
                return;
            }
        }
        itemList.add(new Product(item,count));
    }
    public int getPrice(){
        return itemList.stream().mapToInt(i->i.priceofItem()).sum();
    }
    public void displayOrder(){

        for(int i=0;i<itemList.size();i++){
            System.out.println(String.format("%3d.%-15sx%2d%5d$",i+1,itemList.get(i).getItem().getType(),itemList.get(i).getCount(), itemList.get(i).getItem().getPrice()*itemList.get(i).getCount()));
        }
        System.out.println(String.format("%-22s%5d$","Total:",getPrice()));
    }

    public void removeItem(int idx) throws OrderLockedException {
        if(locker){
            throw new OrderLockedException();
        }
        itemList.remove(idx);
    }
    public void lock() throws EmptyOrder {
        if(itemList.isEmpty()){
            throw new EmptyOrder();
        }
        locker=true;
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
    public int priceofItem(){
        return item.getPrice()*count;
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
            order.displayOrder();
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
            order.displayOrder();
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
            order.displayOrder();
            while (jin.hasNextInt()) {
                try {
                    int idx = jin.nextInt();
                    order.removeItem(idx);
                } catch (Exception e) {
                    System.out.println(e.getClass().getSimpleName());
                }
            }
            System.out.println(order.getPrice());
            order.displayOrder();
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