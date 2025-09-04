package Lab6.zad3;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

class Scheduler<T>{
    Map<Date,T> map;
    public Scheduler() {
        map = new TreeMap<>();
    }
    public void add(Date d, T t){
        map.put(d,t);
    }
    public boolean remove(Date d){
        if(map.containsKey(d)){
            map.remove(d);
            return true;
            }
        else return false;
    }

    public T next(){
        Date now = Date.from(Instant.now());
        Optional<Map.Entry<Date, T>> closest = map.entrySet().stream().filter(e -> e.getKey().after(now)).min(Map.Entry.comparingByKey());
        return closest.get().getValue();
    }
    public T last(){
        Date now = Date.from(Instant.now());
        Optional<Map.Entry<Date, T>> closest = map.entrySet().stream().filter(e -> e.getKey().before(now)).max(Map.Entry.comparingByKey());
        return closest.get().getValue();
    }

    public ArrayList<T> getAll(Date begin, Date end){
       return (ArrayList<T>) map.entrySet().stream().filter(d->d.getKey().after(begin) && d.getKey().before(end)).map(s->s.getValue()).collect(Collectors.toList());
    }
    public T getFirst(){
        Date first = map.keySet().stream().min(Date::compareTo).get();
        return map.get(first);
    }
    public T getLast(){
        Date last = map.keySet().stream().max(Date::compareTo).get();
        return map.get(last);
    }



}

public class SchedulerTest {
    public static void main(String[] args) {
        Scanner jin = new Scanner(System.in);
        int k = jin.nextInt();
        if (k == 0) {
            Scheduler<String> scheduler = new Scheduler<>();
            Date now = new Date();
            scheduler.add(new Date(now.getTime() - 7200000), jin.next());
            scheduler.add(new Date(now.getTime() - 3600000), jin.next());
            scheduler.add(new Date(now.getTime() - 14400000), jin.next());
            scheduler.add(new Date(now.getTime() + 7200000), jin.next());
            scheduler.add(new Date(now.getTime() + 14400000), jin.next());
            scheduler.add(new Date(now.getTime() + 3600000), jin.next());
            scheduler.add(new Date(now.getTime() + 18000000), jin.next());
            System.out.println(scheduler.getFirst());
            System.out.println(scheduler.getLast());
        }
        if (k == 3) { // test Scheduler with String
            Scheduler<String> scheduler = new Scheduler<>();
            Date now = new Date();
            scheduler.add(new Date(now.getTime() - 7200000), jin.next());
            scheduler.add(new Date(now.getTime() - 3600000), jin.next());
            scheduler.add(new Date(now.getTime() - 14400000), jin.next());
            scheduler.add(new Date(now.getTime() + 7200000), jin.next());
            scheduler.add(new Date(now.getTime() + 14400000), jin.next());
            scheduler.add(new Date(now.getTime() + 3600000), jin.next());
            scheduler.add(new Date(now.getTime() + 18000000), jin.next());
            System.out.println(scheduler.next());
            System.out.println(scheduler.last());
            ArrayList<String> res = scheduler.getAll(new Date(now.getTime() - 10000000), new Date(now.getTime() + 17000000));
            Collections.sort(res);
            for (String t : res) {
                System.out.print(t + " , ");
            }
        }
        if (k == 4) { // test Scheduler with ints complex
            Scheduler<Integer> scheduler = new Scheduler<>();
            int counter = 0;
            ArrayList<Date> to_remove = new ArrayList<>();

            while (jin.hasNextLong()) {
                Date d = new Date(jin.nextLong());
                int i = jin.nextInt();
                if ((counter & 7) == 0) {
                    to_remove.add(d);
                }
                scheduler.add(d, i);
                ++counter;
            }
            jin.next();

            SimpleDateFormat sdf = new SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy");
            sdf.setTimeZone(TimeZone.getTimeZone("GMT"));

            while (jin.hasNextLong()) {
                Date l = new Date(jin.nextLong());
                Date h = new Date(jin.nextLong());
                ArrayList<Integer> res = scheduler.getAll(l, h);
                Collections.sort(res);
                System.out.println(sdf.format(l) + " <: " + print(res) + " >: " + sdf.format(h));
            }
            System.out.println("test");
            ArrayList<Integer> res = scheduler.getAll(new Date(0), new Date(Long.MAX_VALUE));
            Collections.sort(res);
            System.out.println(print(res));
            for (Date d : to_remove) {
                scheduler.remove(d);
            }
            res = scheduler.getAll(new Date(0), new Date(Long.MAX_VALUE));
            Collections.sort(res);
            System.out.println(print(res));
        }
    }

    private static <T> String print(ArrayList<T> res) {
        if (res == null || res.isEmpty()) return "NONE";
        StringBuilder sb = new StringBuilder();
        SimpleDateFormat sdf = new SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy");
        sdf.setTimeZone(TimeZone.getTimeZone("GMT"));

        for (T t : res) {
            if (t instanceof Date) {
                sb.append(sdf.format(t)).append(" , ");
            } else {
                sb.append(t).append(" , ");
            }
        }
        return sb.substring(0, sb.length() - 3);
    }
}

