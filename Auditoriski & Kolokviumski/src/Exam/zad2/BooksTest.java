package Exam.zad2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

class Book{
    String title;
    String cateogry;
    float price;

    public Book(String title, String cateogry, float price) {
        this.title = title;
        this.cateogry = cateogry;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public String getCateogry() {
        return cateogry;
    }

    public float getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) %.2f",title,cateogry,price);
    }
}

class BookCollection{
    List<Book> books;

    final Comparator<Book> byTitleThenPrice = Comparator.comparing(Book::getTitle).thenComparing(Book::getPrice);
    final Comparator<Book> byPrice = Comparator.comparing(Book::getPrice).thenComparing(Book::getTitle);
    public BookCollection() {
        this.books=new ArrayList<>();

    }
    public void addBook(Book book){
        books.add(book);
    }
    public void printByCategory(String category){
    //    System.out.println(books.stream().filter(b->b.getCateogry().equals(category)).sorted(byTitleThenPrice).collect(Collectors.toList()));
        books.stream().filter(b->b.getCateogry().equals(category)).sorted(byTitleThenPrice).forEach(b-> System.out.println(b));

    }
    public List<Book> getCheapestN(int n){
        return books.stream().sorted(byPrice).limit(n).collect(Collectors.toList());
    }
}

public class BooksTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        BookCollection booksCollection = new BookCollection();
        Set<String> categories = fillCollection(scanner, booksCollection);
        System.out.println("=== PRINT BY CATEGORY ===");
        for (String category : categories) {
            System.out.println("CATEGORY: " + category);
            booksCollection.printByCategory(category);
        }
        System.out.println("=== TOP N BY PRICE ===");
        print(booksCollection.getCheapestN(n));
    }

    static void print(List<Book> books) {
        for (Book book : books) {
            System.out.println(book);
        }
    }

    static TreeSet<String> fillCollection(Scanner scanner,
                                          BookCollection collection) {
        TreeSet<String> categories = new TreeSet<String>();
        while (scanner.hasNext()) {
            String line = scanner.nextLine();
            String[] parts = line.split(":");
            Book book = new Book(parts[0], parts[1], Float.parseFloat(parts[2]));
            collection.addBook(book);
            categories.add(parts[1]);
        }
        return categories;
    }
}

// Вашиот код овде