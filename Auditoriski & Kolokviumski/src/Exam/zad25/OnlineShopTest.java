package Exam.zad25;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

enum COMPARATOR_TYPE {
    NEWEST_FIRST,
    OLDEST_FIRST,
    LOWEST_PRICE_FIRST,
    HIGHEST_PRICE_FIRST,
    MOST_SOLD_FIRST,
    LEAST_SOLD_FIRST
}

class ProductNotFoundException extends Exception {
    ProductNotFoundException(String message) {
        super(message);
    }
}


class Product {
    String category;
    String id;
    String name;
    LocalDateTime createdAt;
    double price;
     int quantitySold;

    public Product(String category, String id, String name, LocalDateTime createdAt, double price) {
        this.category = category;
        this.id = id;
        this.name = name;
        this.createdAt = createdAt;
        this.price = price;
        this.quantitySold=0;
    }

    public String getCategory() {
        return category;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantitySold() {
        return quantitySold;
    }

    public void setQuantitySold(int quantitySold) {
        this.quantitySold = quantitySold;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", createdAt=" + createdAt +
                ", price=" + price +
                ", quantitySold=" + quantitySold +
                '}';
    }
}


class OnlineShop {
    List<Product> products;


    OnlineShop() {
        this.products=new ArrayList<>();
    }

    void addProduct(String category, String id, String name, LocalDateTime createdAt, double price){
        Product product=new Product(category,id,name,createdAt,price);
        products.add(product);
    }

    double buyProduct(String id, int quantity) throws ProductNotFoundException{
        if(products.stream().noneMatch(p->p.getId().equals(id)))
            throw new ProductNotFoundException(String.format("Product with id %s does not exist in the online shop!", id));
        else{
            Product product = products.stream().filter(p->p.getId().equals(id)).findFirst().get();
            product.setQuantitySold(product.getQuantitySold()+quantity);
            return product.getPrice()*quantity;
        }
    }

    List<List<Product>> listProducts(String category, COMPARATOR_TYPE comparatorType, int pageSize) {
        List<List<Product>> result = new ArrayList<>();
        result.add(new ArrayList<>());

        Comparator<Product> comparator=Comparator.comparing(Product::getCreatedAt).reversed();
        if(category!=null) {
            products=products.stream().filter(p->p.getCategory().equals(category)).collect(Collectors.toList());
        }

        if(comparatorType==COMPARATOR_TYPE.NEWEST_FIRST){
            comparator=Comparator.comparing(Product::getCreatedAt).reversed();
        }else if (comparatorType==COMPARATOR_TYPE.OLDEST_FIRST){
            comparator=Comparator.comparing(Product::getCreatedAt);
        } else if(comparatorType==COMPARATOR_TYPE.LOWEST_PRICE_FIRST){
            comparator=Comparator.comparing(Product::getPrice);
        } else if(comparatorType==COMPARATOR_TYPE.HIGHEST_PRICE_FIRST){
            comparator=Comparator.comparing(Product::getPrice).reversed();
        } else if(comparatorType==COMPARATOR_TYPE.MOST_SOLD_FIRST){
            comparator=Comparator.comparing(Product::getQuantitySold).reversed().thenComparing(Product::getPrice).reversed();
        } else if (comparatorType==COMPARATOR_TYPE.LEAST_SOLD_FIRST){
            comparator=Comparator.comparing(Product::getQuantitySold);
        }

       products=products.stream().sorted(comparator).collect(Collectors.toList());

        for(Product p:products){
            //namesto result.getLast() oti ne go prifaka kompajlerot na courses
            if(result.get(result.size()-1).size()<pageSize){
                result.get(result.size()-1).add(p);
            } else{
                result.add(new ArrayList<>());
                result.get(result.size()-1).add(p);
            }
        }
        return result;
    }

}

public class OnlineShopTest {

    public static void main(String[] args) {
        OnlineShop onlineShop = new OnlineShop();
        double totalAmount = 0.0;
        Scanner sc = new Scanner(System.in);
        String line;
        while (sc.hasNextLine()) {
            line = sc.nextLine();
            String[] parts = line.split("\\s+");
            if (parts[0].equalsIgnoreCase("addproduct")) {
                String category = parts[1];
                String id = parts[2];
                String name = parts[3];
                LocalDateTime createdAt = LocalDateTime.parse(parts[4]);
                double price = Double.parseDouble(parts[5]);
                onlineShop.addProduct(category, id, name, createdAt, price);
            } else if (parts[0].equalsIgnoreCase("buyproduct")) {
                String id = parts[1];
                int quantity = Integer.parseInt(parts[2]);
                try {
                    totalAmount += onlineShop.buyProduct(id, quantity);
                } catch (ProductNotFoundException e) {
                    System.out.println(e.getMessage());
                }
            } else {
                String category = parts[1];
                if (category.equalsIgnoreCase("null"))
                    category=null;
                String comparatorString = parts[2];
                int pageSize = Integer.parseInt(parts[3]);
                COMPARATOR_TYPE comparatorType = COMPARATOR_TYPE.valueOf(comparatorString);
                printPages(onlineShop.listProducts(category, comparatorType, pageSize));
            }
        }
        System.out.println("Total revenue of the online shop is: " + totalAmount);

    }

    private static void printPages(List<List<Product>> listProducts) {
        for (int i = 0; i < listProducts.size(); i++) {
            System.out.println("PAGE " + (i + 1));
            listProducts.get(i).forEach(System.out::println);
        }
    }
}

