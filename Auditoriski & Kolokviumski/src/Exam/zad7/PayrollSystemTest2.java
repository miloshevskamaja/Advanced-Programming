package Exam.zad7;

import java.util.*;
import java.util.stream.Collectors;

class Employee implements Comparable<Employee>{
    String type;
    String id;
    String level;
    double salary;
    double bonus;

    public Employee(String type, String id, String level) {
        this.type = type;
        this.id = id;
        this.level = level;
        this.salary=0.0;
        this.bonus=0;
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

    public int ticketCount(){
        return 0;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public double calculateSalary(Map<String,Double> map, String bonus){
        return 0.0;
    }
    public double getOverTimeSalary(Map<String,Double>map){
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
class HourlyEmployee extends Employee {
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

    public double getOverTimeSalary(Map<String,Double>map){
        double salaryPerHour=map.get(this.getLevel());
        return getOverTimeHours()*salaryPerHour*1.5;
    }
    public double calculateSalary(Map<String,Double> map, String bonus1){
        double salaryCal;
        double salaryPerHour = map.get(this.getLevel());
        double bonus = salaryPerHour * 1.5;
        if(getOverTimeHours()!=0.0){
            salaryCal = (salaryPerHour*40) + (bonus*getOverTimeHours());
        } else salaryCal = salaryPerHour * hours;
        this.setSalary(salaryCal);

        double procentBonus=0.0;
        double newestBonus=0.0;
        if(bonus1.contains("%")){
            procentBonus=Double.parseDouble(bonus1.substring(0,bonus1.length()-1));
            newestBonus = (procentBonus*getSalary())/100.0;
        } else newestBonus=Double.parseDouble(bonus1);
        this.setSalary(salaryCal+newestBonus);
        this.setBonus(newestBonus);
        return salaryCal+newestBonus;
    }
    @Override
    public String toString() {
        StringBuilder sb=new StringBuilder();
        sb.append( String.format("Employee ID: %s Level: %s Salary: %.2f Regular hours: %.2f Overtime hours: %.2f ",getId(),getLevel(),getSalary(),getRegularHours(),getOverTimeHours()));
        if(bonus!=0){
            sb.append(String.format("Bonus: %.2f",bonus));
        }
        return sb.toString();

    }
}
class FreelanceEmployee extends Employee {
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

    public double calculateSalary(Map<String,Double> map, String bonus){
        double ticketRate = map.get(this.getLevel());
        double salaryCal= ticketPoints()*ticketRate;
        this.setSalary(salaryCal);
        double procentBonus=0.0;
        double newestBonus=0.0;
        if(bonus.contains("%")){
            procentBonus=Double.parseDouble(bonus.substring(0,bonus.length()-1));
            newestBonus = (procentBonus*getSalary())/100.0;
        } else newestBonus=Double.parseDouble(bonus);
        this.setSalary(salaryCal+newestBonus);
        this.setBonus(newestBonus);
        return salaryCal+newestBonus;

    }
    public double getOverTimeSalary(Map<String,Double>map){
        return -1;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append( String.format("Employee ID: %s Level: %s Salary: %.2f Tickets count: %d Tickets points: %d ",getId(),getLevel(),getSalary(),ticketCount(),ticketPoints()));
        if(bonus!=0){
            sb.append(String.format("Bonus: %.2f",bonus));
        }
       return sb.toString();
    }
}

class BonusNotAllowedException extends Exception{
    public BonusNotAllowedException(double bonus) {
        super(String.format("Bonus of %.2f$ not allowed",bonus));
    }
}
class PayrollSystem{
    Map<String,Double> hourlyRateByLevel;
    Map<String,Double> ticketRateByLevel;
    Map<Employee, Double> employeesWithBonus;
    PayrollSystem(Map<String,Double> hourlyRateByLevel, Map<String,Double> ticketRateByLevel){
        this.hourlyRateByLevel=hourlyRateByLevel;
        this.ticketRateByLevel=ticketRateByLevel;
        this.employeesWithBonus=new HashMap<>();
    }

    public Employee createEmployee (String line) throws BonusNotAllowedException {
        String[] part=line.split("\\s+");
        String bonus="0";
        double finalBonus=0.0;
        double fixBonus = 0.0;
        double procentBonus = 0.0;
        if(part.length>1) {
            bonus = part[1];
            if (bonus.contains("%"))
                procentBonus = Double.parseDouble(bonus.substring(0, bonus.length() - 1));
            else fixBonus = Double.parseDouble(bonus);

            if (procentBonus > 20)
                throw new BonusNotAllowedException(procentBonus);
            if (fixBonus > 1000)
                throw new BonusNotAllowedException(fixBonus);

        }

        String[] parts = part[0].split(";");
        if(parts[0].equals("F")){
            FreelanceEmployee fle= new FreelanceEmployee(parts[0],parts[1],parts[2],new ArrayList<>());
            for(int i=3;i<parts.length;i++)
                fle.getTickets().add(Integer.parseInt(parts[i]));
            //double salary = fle.getSalary();
            if(fixBonus!=0){
                finalBonus=fixBonus;
            }else{
                finalBonus = procentBonus;
            }

            fle.calculateSalary(ticketRateByLevel,bonus);
            employeesWithBonus.put(fle,finalBonus);
            //double finalBonus1 = finalBonus;
           // employeesWithBonus.keySet().stream().filter(e->e.getType().equals("F")).forEach(e->e.calculateSalary(ticketRateByLevel, finalBonus1));
            return fle;
        }else{
            HourlyEmployee he=new HourlyEmployee(parts[0],parts[1],parts[2],Double.parseDouble(parts[3]));
            //double salary = he.getSalary();
            if(fixBonus!=0){
                finalBonus=fixBonus;
            }else{
                finalBonus = procentBonus;
            }
            he.calculateSalary(hourlyRateByLevel,bonus);
            employeesWithBonus.put(he,finalBonus);
            //double finalBonus2 = finalBonus;
            //employeesWithBonus.keySet().stream().filter(e->e.getType().equals("H")).forEach(e->e.calculateSalary(hourlyRateByLevel, finalBonus2));
            return he;
        }
    }

    public Map<String, Double> getOvertimeSalaryForLevels (){
        return employeesWithBonus.keySet().stream().collect(Collectors.groupingBy(
                e->e.getLevel(),
                (Collectors.summingDouble(e->e.getOverTimeSalary(hourlyRateByLevel)))
        ));
    }

    public void printStatisticsForOvertimeSalary (){
        DoubleSummaryStatistics summaryStatistics= employeesWithBonus.keySet().stream().filter(e->e.getType().equals("H")).mapToDouble(e->e.getOverTimeSalary(hourlyRateByLevel)).summaryStatistics();
        System.out.println(String.format("Statistics for overtime salary: Min: %.2f Average: %.2f Max: %.2f Sum: %.2f",summaryStatistics.getMin(), summaryStatistics.getAverage(),summaryStatistics.getMax(),summaryStatistics.getSum()));
    }

    public Map<String, Integer> ticketsDoneByLevel(){
        return employeesWithBonus.keySet().stream().filter(e->e.getType().equals("F")).collect(Collectors.groupingBy(
                e->e.getLevel(),
                Collectors.summingInt(e->e.ticketCount())
                )

        );
    }

    public Collection<Employee> getFirstNEmployeesByBonus (int n){
        return employeesWithBonus.entrySet().stream()
                .sorted(Map.Entry.<Employee,Double>comparingByValue().reversed())
                .limit(n)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

}


public class PayrollSystemTest2 {

    public static void main(String[] args) {

        Map<String, Double> hourlyRateByLevel = new LinkedHashMap<>();
        Map<String, Double> ticketRateByLevel = new LinkedHashMap<>();
        for (int i = 1; i <= 10; i++) {
            hourlyRateByLevel.put("level" + i, 11 + i * 2.2);
            ticketRateByLevel.put("level" + i, 5.5 + i * 2.5);
        }

        Scanner sc = new Scanner(System.in);

        int employeesCount = Integer.parseInt(sc.nextLine());

        PayrollSystem ps = new PayrollSystem(hourlyRateByLevel, ticketRateByLevel);
        Employee emp = null;
        for (int i = 0; i < employeesCount; i++) {
            try {
                emp = ps.createEmployee(sc.nextLine());
            } catch (BonusNotAllowedException e) {
                System.out.println(e.getMessage());
            }
        }

        int testCase = Integer.parseInt(sc.nextLine());

        switch (testCase) {
            case 1: //Testing createEmployee
                if (emp != null)
                    System.out.println(emp);
                break;
            case 2: //Testing getOvertimeSalaryForLevels()
                ps.getOvertimeSalaryForLevels().forEach((level, overtimeSalary) -> {
                    System.out.printf("Level: %s Overtime salary: %.2f\n", level, overtimeSalary);
                });
                break;
            case 3: //Testing printStatisticsForOvertimeSalary()
                ps.printStatisticsForOvertimeSalary();
                break;
            case 4: //Testing ticketsDoneByLevel
                ps.ticketsDoneByLevel().forEach((level, overtimeSalary) -> {
                    System.out.printf("Level: %s Tickets by level: %d\n", level, overtimeSalary);
                });
                break;
            case 5: //Testing getFirstNEmployeesByBonus (int n)
                ps.getFirstNEmployeesByBonus(Integer.parseInt(sc.nextLine())).forEach(System.out::println);
                break;
        }

    }
}