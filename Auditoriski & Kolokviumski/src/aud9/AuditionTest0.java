package aud9;

import java.util.*;

class Participant0 {
    String city;
    String code;
    String name;
    int age;

    public Participant0(String city, String code, String name, int age) {
        this.city = city;
        this.code = code;
        this.name = name;
        this.age = age;
    }

    public String getCity() {
        return city;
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
        return String.format("%s %s %d", code,name,age);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Participant0 that = (Participant0) object;
        return Objects.equals(code, that.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}

class Audition0 {

    Map<String, Set<Participant0>> participantsByCity;

    public Audition0() {
        this.participantsByCity=new HashMap<>();
    }

    void addParticipant(String city, String code, String name, int age){
        Participant0 p =new Participant0(city,code,name,age);
        if(!participantsByCity.containsKey(city)){
            participantsByCity.put(city,new HashSet<>());
        }
        participantsByCity.get(city).add(p);
    }
    void listByCity(String city){
        Set<Participant0> sortedSet = new TreeSet<>(Comparator.comparing(Participant0::getName)
                .thenComparingInt(Participant0::getAge)
                .thenComparing(Participant0::getCode));

        sortedSet.addAll(participantsByCity.get(city));

        sortedSet.stream().forEach(p-> System.out.println(p));

    }


}

public class AuditionTest0 {
    public static void main(String[] args) {
        Audition0 audition = new Audition0();
        List<String> cities = new ArrayList<String>();
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(";");
            if (parts.length > 1) {
                audition.addParticipant(parts[0], parts[1], parts[2],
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
