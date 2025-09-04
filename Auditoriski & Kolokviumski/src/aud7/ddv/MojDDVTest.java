package aud7.ddv;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

enum TaxType{
    A,B,V
}
class Item {
    private int price;
    private TaxType taxType;

    public Item(int price, TaxType taxType) {
        this.price = price;
        this.taxType = taxType;
    }
    public Item(int price){
        this.price=price;
    }

    public int getPrice() {
        return price;
    }

    public TaxType getTaxType() {
        return taxType;
    }

    public double getCalculatedTax(){
        if(taxType.equals(TaxType.A))
            return 0.18*price;
        else if(taxType.equals(TaxType.B))
            return 0.05*price;
        else return 0;
    }

    public void setTaxType(TaxType taxType) {
        this.taxType = taxType;
    }
}

class Receipt implements Comparable<Receipt> {
    List<Item> items;
    private long id;

    public Receipt(List<Item> items, long id) {
        this.items = items;
        this.id = id;
    }

    public Receipt(long id) {
        this.items = new ArrayList<>();
        this.id = id;
    }

    public long getId() {
        return id;
    }

    public static Receipt create(String line) throws AmountNotAllowedException {
        String[] parts=line.split("\\s+");
        long id=Long.parseLong(parts[0]);

        List<Item> items1 = new ArrayList<>();
        Arrays.stream(parts)
                .skip(1)
                .forEach(i->{
                    if(Character.isDigit(i.charAt(0))){
                        items1.add(new Item(Integer.parseInt(i)));
                    } else{
                        items1.get(items1.size()-1).setTaxType(TaxType.valueOf(i));
                    }
                });

        if(totalAmount(items1)>30000){
            throw new AmountNotAllowedException(totalAmount(items1));
        }
        return new Receipt(items1,id);
    }

    public static int totalAmount(List<Item> items){
        return items.stream().mapToInt(i->i.getPrice()).sum();
    }
    public int totalAmount(){
        return items.stream().mapToInt(i->i.getPrice()).sum();
    }
    public double totalTax(){
        double sum= items.stream().mapToDouble(i->i.getCalculatedTax()).sum() * 0.15;
        return BigDecimal.valueOf(sum)
                .setScale(2, RoundingMode.FLOOR)
                .doubleValue();
    }


    @Override
    public int compareTo(Receipt other) {
        return Comparator.comparing(Receipt::totalTax)
                .thenComparing(Receipt::totalAmount)
                .compare(this,other);
    }

    @Override
    public String toString() {
        return String.format("%10d\t%10d\t%10.5f",id,totalAmount(),Math.floor(totalTax()));
    }
}


class MojDDV {
    private List<Receipt> receiptList;

    public MojDDV() {
        this.receiptList = new ArrayList<>();
    }

    public void readRecords(InputStream in){
        BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(in));
        receiptList=bufferedReader.lines()
                .map(line->{
                    try {
                        return Receipt.create(line);
                    } catch (AmountNotAllowedException e) {
                        System.out.println(e.getMessage());
                        return null;
                    }
                })
                .collect(Collectors.toList());

        receiptList=receiptList.stream().filter(Objects::nonNull).collect(Collectors.toList());

    }
    public void printSorted(PrintStream out){
        PrintWriter printWriter=new PrintWriter(out);

        receiptList.stream().sorted().forEach(i->printWriter.println(i.toString()));

        printWriter.flush();
    }
    public void printStatistics(PrintStream out){
        PrintWriter printWriter=new PrintWriter(out);

        DoubleSummaryStatistics summaryStatistics=receiptList.stream()
                .mapToDouble(i->i.totalTax())
                .summaryStatistics();

        printWriter.println(String.format("min:\t%5.3f\nmax:\t%5.3f\nsum:\t%5.3f\ncount:\t%5d\navg:\t%5.3f\n",summaryStatistics.getMin(),
                summaryStatistics.getMax(),
                summaryStatistics.getSum(),
                summaryStatistics.getCount(),
                summaryStatistics.getAverage()));
        printWriter.flush();
    }
    public void printTaxReturns (OutputStream outputStream){
        PrintWriter pw = new PrintWriter(outputStream);
        receiptList.forEach(r-> pw.println(r));

        pw.flush();
    }
}
public class MojDDVTest {
    public static void main(String[] args) {
        MojDDV mojDDV=new MojDDV();
        System.out.println("READING RECORDS FROM INPUT STREAM");
        mojDDV.readRecords(System.in);

        System.out.println("PRINTING SORTED RECORDS BY TAX RETURNS TO OUTPUT STREAM");
        mojDDV.printSorted(System.out);

        System.out.println("PRINTING SUMMARY STATISTICS FOR TAX RETURNS TO OUTPUT STREAM");
        mojDDV.printStatistics(System.out);
    }
}
