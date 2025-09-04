package Exam.zad22;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

class WrongDateException extends Exception{
    public WrongDateException(Date date) {
        super(String.format("Wrong date: %s",date));
    }
}
class Event{
    String name;
    String location;
    Date date;

    public Event(String name, String location, Date date) {
        this.name = name;
        this.location = location;
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public Date getDate() {
        return date;
    }
    public LocalDateTime getDateLdt(){
        LocalDateTime ldt = this.date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        return ldt;
    }
    public int getMonth(){
        return getDateLdt().getMonthValue();
    }


    @Override
    public String toString() {
        DateFormat df = new SimpleDateFormat("dd MMM, yyyy HH:mm");
        return df.format(date)+" at "+location+", "+name;
    }
}

class EventCalendar{
    int year;
    List<Event> eventList;
    Map<Integer, Integer> eventsPerMonth;

    public EventCalendar(int year) {
        this.year = year;
        this.eventList=new ArrayList<>();
        this.eventsPerMonth=new TreeMap<>();
        eventsPerMonth.put(1,0);
        eventsPerMonth.put(2,0);
        eventsPerMonth.put(3,0);
        eventsPerMonth.put(4,0);
        eventsPerMonth.put(5,0);
        eventsPerMonth.put(6,0);
        eventsPerMonth.put(7,0);
        eventsPerMonth.put(8,0);
        eventsPerMonth.put(9,0);
        eventsPerMonth.put(10,0);
        eventsPerMonth.put(11,0);
        eventsPerMonth.put(12,0);
    }
    public void addEvent(String name, String location, Date date) throws WrongDateException {
        LocalDateTime ldt = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        if(ldt.getYear()!=year){
            throw new WrongDateException(date);
        }
        eventList.add(new Event(name,location,date));
    }
    public void listEvents(Date date){
        LocalDateTime ldt = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        List<Event> list = eventList.stream().filter(e->e.getDateLdt().toLocalDate().equals(ldt.toLocalDate())).collect(Collectors.toList());
        if(list.isEmpty())
            System.out.println("No events on this day!");
        else {
            list.stream().sorted(Comparator.comparing(Event::getDateLdt).thenComparing(Event::getName)).forEach(e -> System.out.println(e));
        }

    }
    public void listByMonth(){
        for(int i=0;i<eventList.size();i++){
            eventsPerMonth.compute(eventList.get(i).getMonth(),(k,v)-> (v==null)? 1 : v+1);
        }
        eventsPerMonth.entrySet().stream().forEach(e-> System.out.println(e.getKey() + " : "+e.getValue()));
    }
}

public class EventCalendarTest {
    public static void main(String[] args) throws ParseException {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        int year = scanner.nextInt();
        scanner.nextLine();
        EventCalendar eventCalendar = new EventCalendar(year);
        DateFormat df = new SimpleDateFormat("dd.MM.yyyy HH:mm");
        for (int i = 0; i < n; ++i) {
            String line = scanner.nextLine();
            String[] parts = line.split(";");
            String name = parts[0];
            String location = parts[1];
            Date date = df.parse(parts[2]);
            try {
                eventCalendar.addEvent(name, location, date);
            } catch (WrongDateException e) {
                System.out.println(e.getMessage());
            }
        }
        Date date = df.parse(scanner.nextLine());
        eventCalendar.listEvents(date);
        eventCalendar.listByMonth();
    }
}

// vashiot kod ovde