package aud7;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

class InvalidIdException extends Exception{
    public InvalidIdException(String id) {
        super(String.format("%s is not a valid sales rep ID",id));
    }
}
abstract class Client {
     String clientId;
     double minutes;
     int SMSs;
     double GBs;

     private static boolean isIdValid(String id){
         if(id.length()!=3){
             return false;
         }
         return id.chars().allMatch(i->Character.isDigit(i));
     }
    public Client(double minutes, int SMSs, double GBs,String clientId) throws InvalidIdException {
         if(!isIdValid(clientId)){
             throw new InvalidIdException(clientId);
         }
        this.minutes = minutes;
        this.SMSs = SMSs;
        this.GBs = GBs;
        this.clientId=clientId;
    }
    abstract double totalPrice();
    abstract String getType();
    abstract double commission();
}

class SClient extends Client {
    static double BASE_PRICE_S=500.0;
    static double FREE_MINUTES_S=100.0;
    static int FREE_SMSs=50;
    static double FREE_GBs=5.0;

    static double PRICE_PER_MINUTES=5.0;
    static double PRICE_PER_SMS=6.0;
    static double PRICE_PER_GB=25.0;

    public SClient(double minutes, int SMSs, double GBs, String clientId) throws InvalidIdException {
        super(minutes, SMSs, GBs,clientId);
    }

    @Override
    double totalPrice() {
        double total=BASE_PRICE_S;
        if(minutes >FREE_MINUTES_S)
            total+=(PRICE_PER_MINUTES * (minutes-FREE_MINUTES_S));
        if(SMSs>FREE_SMSs)
            total+=(PRICE_PER_SMS * (SMSs-FREE_SMSs));
        if(GBs>FREE_GBs)
            total+=(PRICE_PER_GB * (GBs-FREE_GBs));

        return total;
    }

    @Override
    String getType() {
        return "S";
    }

    @Override
    double commission() {
        return totalPrice()*0.04;
    }
}
class MClient extends Client {
    static double BASE_PRICE_M=750.0;
    static double FREE_MINUTES_M=150.0;
    static int FREE_SMSs=60;
    static double FREE_GBs=10.0;

    static double PRICE_PER_MINUTES=4.0;
    static double PRICE_PER_SMS=4.0;
    static double PRICE_PER_GB=20.0;

    public MClient(double minutes, int SMSs, double GBs, String clientId) throws InvalidIdException {
        super(minutes, SMSs, GBs,clientId);
    }

    @Override
    double totalPrice() {
        double total=BASE_PRICE_M;
        if(minutes >FREE_MINUTES_M)
            total+=(PRICE_PER_MINUTES * (minutes-FREE_MINUTES_M));
        if(SMSs>FREE_SMSs)
            total+=(PRICE_PER_SMS * (SMSs-FREE_SMSs));
        if(GBs>FREE_GBs)
            total+=(PRICE_PER_GB * (GBs-FREE_GBs));

        return total;
    }

    @Override
    String getType() {
        return "M";
    }

    @Override
    double commission() {
        return totalPrice()*0.07;
    }
}
class SaleRep implements Comparable<SaleRep>{
    private String id;
    private List<Client> clients;

    public SaleRep(String id, List<Client> clients) {
        this.id = id;
        this.clients = clients;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Client> getClients() {
        return clients;
    }

    public void setClients(List<Client> clients) {
        this.clients = clients;
    }

    @Override
    public String toString() {
        DoubleSummaryStatistics doubleSummaryStatistics=clients.stream().mapToDouble(c->c.totalPrice()).summaryStatistics();
        return String.format("%s %d %2f %2f %2f %2f",
                id,
                doubleSummaryStatistics.getCount(),
                doubleSummaryStatistics.getMin(),
                doubleSummaryStatistics.getAverage(),
                doubleSummaryStatistics.getMax(),
                totalComision());
    }

    private static boolean isIdValid(String id){
        if(id.length()!=3){
            return false;
        }
        return id.chars().allMatch(i->Character.isDigit(i));

    }

    public static SaleRep create(String line) throws InvalidIdException {
        String[] parts=line.split("\\s+");
        String id = parts[0];
        if(!isIdValid(id)){
            throw new InvalidIdException(id);
        }
        String customerId;
        String type;
        double minutes;
        int sms;
        double gb;
        List<Client> clients = new ArrayList<>();
        for(int i=1;i< parts.length;i+=5) {
            customerId = parts[i];
            type=parts[i+1];
            minutes=Double.parseDouble(parts[i+2]);
            sms=Integer.parseInt(parts[i+3]);
            gb=Double.parseDouble(parts[i+4]);

            try {
                if(type.equals("M")){
                    clients.add(new MClient(minutes,sms,gb,customerId));
                }else {
                    clients.add(new SClient(minutes,sms,gb,customerId));
                }
            } catch (InvalidIdException e) {
                System.out.println(e.getMessage());
            }
        }
        return new SaleRep(id,clients);
    }

    @Override
    public int compareTo(SaleRep o) {
        return Double.compare(this.totalComision(),o.totalComision());
    }

    private double totalComision(){
        return clients.stream().mapToDouble(c->c.commission()).sum();
    }
}


class MobileOperator{
    private List<SaleRep> saleReps;

    public void readSalesRepData(InputStream in) throws IOException {
        BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(in));
        saleReps=bufferedReader.lines()
                .map(l-> {
                    try {
                        return SaleRep.create(l);
                    } catch (InvalidIdException e) {
                        System.out.println(e.getMessage());
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        bufferedReader.close();
    }

    public void printSalesResport(PrintStream out) {
        PrintWriter printWriter=new PrintWriter(out);

        saleReps.stream().sorted(Comparator.reverseOrder()).forEach(s->printWriter.println(s));
        printWriter.flush();
    }
}

public class MobileOperatorTest {
    public static void main(String[] args) {
        MobileOperator mobileOperator=new MobileOperator();
        System.out.println("READING OF THE SALE REPORTS");
        try {
            mobileOperator.readSalesRepData(System.in);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("PRINTING FINAL REPORTS FOR SALES REPRESENTATIVES");
        mobileOperator.printSalesResport(System.out);
    }
}
