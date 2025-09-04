package aud7.cakes2;

enum Type{
    CAKE,PIE
        };
abstract class Item {
    private String itemName;
    private int itemPrice;


    public Item(String itemName, int itemPrice) {
        this.itemName = itemName;
        this.itemPrice=itemPrice;
    }
    public Item(String itemName) {
        this.itemName = itemName;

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

    public int getItemPrice() {
        return itemPrice;
    }

    abstract Type getType();
}

class Cake extends Item{

    public Cake(String itemName) {
        super(itemName);
    }

    @Override
    Type getType() {
        return Type.CAKE;
    }
}

class Pie extends Item{
    public Pie(String itemName) {
        super(itemName);
    }

    @Override
    Type getType() {
        return Type.PIE;
    }

    @Override
    public int getItemPrice() {
        return super.getItemPrice()+50;
    }
}



