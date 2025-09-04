package Midterm1.zad1;

import java.io.*;
import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Participant implements Comparable<Participant>{
    String id;
    LocalTime start;
    LocalTime end;

    public Participant(String id, LocalTime start, LocalTime end) {
        this.id = id;
        this.start = start;
        this.end = end;
    }

    public LocalTime duration(){
        Duration duration = Duration.between(start,end);
        LocalTime finalD = LocalTime.ofSecondOfDay(duration.getSeconds());
        return finalD;
    }

    @Override
    public String toString() {
        String timeFormatted = duration().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        return id+" "+timeFormatted;
    }

    @Override
    public int compareTo(Participant o) {
        return duration().compareTo(o.duration());
    }

    public static Participant createParticipant(String line){
        String[] parts=line.split("\\s+");
        String[] startP = parts[1].split(":");
        String[] endP = parts[2].split(":");

        LocalTime start = LocalTime.parse(parts[1]);
        LocalTime end = LocalTime.parse(parts[2]);
        return new Participant(parts[0],start,end);
    }

}

class TeamRace{
    static LocalTime getTime(int hours, int minutes,int seconds){
        int finalSeconds=seconds%60;

        int finalMinutes=(seconds/60)+(minutes%60);
        int finalHours=(minutes/60)+hours;
        return LocalTime.of(finalHours,finalMinutes,finalSeconds);
    }

     static void findBestTeam(InputStream is, OutputStream os) throws IOException{
        BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(is));
         List<Participant> bestRunners=bufferedReader
                .lines()
                .map(l->Participant.createParticipant(l))
                .sorted()
                .limit(4)
                .collect(Collectors.toList());

         PrintWriter printWriter=new PrintWriter(os);

         bestRunners.forEach(System.out::println);
         int seconds=bestRunners.stream().mapToInt(r->r.duration().getSecond()).sum();
         int minutes=bestRunners.stream().mapToInt(r->r.duration().getMinute()).sum();
         int hours=bestRunners.stream().mapToInt(r->r.duration().getHour()).sum();
         LocalTime time = getTime(hours,minutes,seconds);
         System.out.println(time);
         printWriter.flush();

    }
}

public class RaceTest {
    public static void main(String[] args) {

        try {
            TeamRace.findBestTeam(System.in, System.out);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}