package aud7.cakes2;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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

        return orderId + " "+ itemList.size()+ " "+totalPies()+" "+totalCakes()+" "+sumOfOrders();
    }

    public static Order create(String line, int minItemsPerOrder) throws InvalidOrderException {
        String[] parts=line.split("\\s+");
        int id=Integer.parseInt(parts[0]);

        List<Item> items=new ArrayList<>();
        Arrays.stream(parts)
                .skip(1)
                .forEach(i->{
                    if(Character.isAlphabetic(i.charAt(0)))
                        if(i.charAt(0)=='C')
                            items.add(new Cake(i));
                        else
                            items.add(new Pie(i));
                    else
                        items.get(items.size()-1).setItemPrice(Integer.parseInt(i));

                });
        if(items.size()<minItemsPerOrder){
            throw new InvalidOrderException(id);
        }
        return new Order(id,items);
    }

    public int sumOfOrders(){
        return itemList.stream().mapToInt(i->i.getItemPrice()).sum();
    }
    public int totalPies(){
        return (int)itemList.stream().filter(i->i.getType().equals(Type.PIE)).count();
    }
    public int totalCakes(){
        return (int)itemList.stream().filter(i->i.getType().equals(Type.CAKE)).count();
    }

    @Override
    public int compareTo(Order o) {
        //first way of reversed order
        //return Integer.compare(o.sumOfOrders(),this.sumOfOrders());
        return Integer.compare(this.sumOfOrders(),o.sumOfOrders());
    }
}

