package Exam.zad6;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

class Employee implements Comparable<Employee>{
    String type;
    String id;
    String level;
    double salary;

    public Employee(String type, String id, String level) {
        this.type = type;
        this.id = id;
        this.level = level;
        this.salary=0.0;
    }

    public String getType() {
        return type;
    }

    public String getId() {
        return id;
    }

    public String getLevel() {
        return level;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public static Employee createEmployee(String line){
        String[] parts=line.split(";");
        if(parts[0].equals("F")){
            FreelanceEmployee fle= new FreelanceEmployee(parts[0],parts[1],parts[2],new ArrayList<>());
            for(int i=3;i<parts.length;i++)
                fle.getTickets().add(Integer.parseInt(parts[i]));
            return fle;
        }else{
            return new HourlyEmployee(parts[0],parts[1],parts[2],Double.parseDouble(parts[3]));
        }
    }
    public double calculateSalary(Map<String,Double> map){
        return 0.0;
    }

    @Override
    public String toString() {
        return "";
    }

    @Override
    public int compareTo(Employee o) {
        int cmp = Double.compare(o.getSalary(),this.getSalary());
        if(cmp == 0){
            return this.getLevel().compareTo(o.getLevel());
        }
        return cmp;
    }
}
class HourlyEmployee extends Employee{
    double hours;

    public HourlyEmployee(String type, String id, String level, double hours) {
        super(type, id, level);
        this.hours=hours;
    }
    public double getOverTimeHours(){
        if(hours>40.0){
            return hours-40.0;
        }else return 0.0;
    }
    public double getRegularHours(){
        if(hours>40.0)
            return 40.0;
        else return hours;
    }
    public double calculateSalary(Map<String,Double> map){
        double salaryCal;
        double salaryPerHour = map.get(this.getLevel());
        double bonus = salaryPerHour * 1.5;
        if(getOverTimeHours()!=0.0){
            salaryCal = (salaryPerHour*40) + (bonus*getOverTimeHours());
        } else salaryCal = salaryPerHour * hours;
        this.setSalary(salaryCal);
        return salaryCal;
    }
    @Override
    public String toString() {
        return String.format("Employee ID: %s Level: %s Salary: %.2f Regular hours: %.2f Overtime hours: %.2f",getId(),getLevel(),getSalary(),getRegularHours(),getOverTimeHours());
    }
}
class FreelanceEmployee extends Employee{
    List<Integer> tickets;

    public FreelanceEmployee(String type, String id, String level,List<Integer> tickets) {
        super(type, id, level);
        this.tickets=tickets;
    }

    public List<Integer> getTickets() {
        return tickets;
    }

    public int ticketCount(){
        return tickets.size();
    }
    public int ticketPoints(){
        return tickets.stream().mapToInt(i->i).sum();
    }

    public double calculateSalary(Map<String,Double> map){
        double ticketRate = map.get(this.getLevel());
        double salaryCal= ticketPoints()*ticketRate;
        this.setSalary(salaryCal);
        return salaryCal;
    }
    @Override
    public String toString() {
        return String.format("Employee ID: %s Level: %s Salary: %.2f Tickets count: %d Tickets points: %d",getId(),getLevel(),getSalary(),ticketCount(),ticketPoints());
    }
}

class PayrollSystem{
    Map<String,Double> hourlyRateByLevel;
    Map<String,Double> ticketRateByLevel;
    Collection<Employee> employees;


    PayrollSystem(Map<String,Double> hourlyRateByLevel, Map<String,Double> ticketRateByLevel){
        this.hourlyRateByLevel=hourlyRateByLevel;
        this.ticketRateByLevel=ticketRateByLevel;
        this.employees=new TreeSet<>();
    }
    public void readEmployees (InputStream is){
        BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(is));
        employees=bufferedReader.lines().map(l->Employee.createEmployee(l)).collect(Collectors.toSet());
        employees.stream().filter(e->e.getType().equals("F")).forEach(e->e.calculateSalary(ticketRateByLevel));
        employees.stream().filter(e->e.getType().equals("H")).forEach(e->e.calculateSalary(hourlyRateByLevel));
    }

    public Map<String, Set<Employee>> printEmployeesByLevels (OutputStream os, Set<String> levels){
        PrintWriter printWriter = new PrintWriter(os);
        return employees.stream().filter(e->levels.contains(e.getLevel())).collect(Collectors.groupingBy(
                e->e.getLevel(),
                Collectors.toCollection(()-> new TreeSet<>())
        ));
    }

}


public class PayrollSystemTest {

    public static void main(String[] args) {

        Map<String, Double> hourlyRateByLevel = new LinkedHashMap<>();
        Map<String, Double> ticketRateByLevel = new LinkedHashMap<>();
        for (int i = 1; i <= 10; i++) {
            hourlyRateByLevel.put("level" + i, 10 + i * 2.2);
            ticketRateByLevel.put("level" + i, 5 + i * 2.5);
        }

        PayrollSystem payrollSystem = new PayrollSystem(hourlyRateByLevel, ticketRateByLevel);

        System.out.println("READING OF THE EMPLOYEES DATA");
        payrollSystem.readEmployees(System.in);

        System.out.println("PRINTING EMPLOYEES BY LEVEL");
        Set<String> levels = new LinkedHashSet<>();
        for (int i=5;i<=10;i++) {
            levels.add("level"+i);
        }
        Map<String, Set<Employee>> result = payrollSystem.printEmployeesByLevels(System.out, levels);
        result.forEach((level, employees) -> {
            System.out.println("LEVEL: "+ level);
            System.out.println("Employees: ");
            employees.forEach(System.out::println);
            System.out.println("------------");
        });


    }
}