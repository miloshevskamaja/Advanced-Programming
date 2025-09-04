package aud9;

import java.util.*;

class Participant implements Comparable<Participant>{
    String code;
    String name;
    int age;

    public Participant( String code, String name, int age) {
        this.code = code;
        this.name = name;
        this.age = age;
    }


    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return String.format("%s %s %d", getCode(),getName(),getAge());
    }

    @Override
    public int compareTo(Participant o) {
        Comparator<Participant> byNameAndAge = Comparator.comparing(Participant::getName).thenComparing(Participant::getAge).thenComparing(Participant::getCode);
        return byNameAndAge.compare(this,o);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Participant that = (Participant) object;
        return Objects.equals(code, that.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}

class Audition{

    Map<String, Set<Participant>> participantsByCity;

    public Audition() {
        this.participantsByCity=new HashMap<>();
    }

    void addParticpant(String city, String code, String name, int age){
        participantsByCity.putIfAbsent(city, new HashSet<>());
        Participant p = new Participant(code,name,age);
        participantsByCity.get(city).add(p);
    }
    void listByCity(String city){
        participantsByCity.get(city).stream().sorted().forEach(System.out::println);
    }
}

public class AuditionTest {
    public static void main(String[] args) {
        Audition audition = new Audition();
        List<String> cities = new ArrayList<String>();
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(";");
            if (parts.length > 1) {
                audition.addParticpant(parts[0], parts[1], parts[2],
                        Integer.parseInt(parts[3]));
            } else {
                cities.add(line);
            }
        }
        for (String city : cities) {
            System.out.printf("+++++ %s +++++\n", city);
            audition.listByCity(city);
        }
        scanner.close();
    }
}