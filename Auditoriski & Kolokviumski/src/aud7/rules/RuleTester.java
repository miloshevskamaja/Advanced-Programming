package aud7.rules;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;


class Rule<T,V> {
    private Predicate<T> predicate;
    private Function<T,V> function;

    public Optional<V> apply(T input){
        if(predicate.test(input))
            return Optional.of(function.apply(input));
        return Optional.empty();
    }

    public Rule(Predicate<T> predicate, Function<T, V> function) {
        this.predicate = predicate;
        this.function = function;
    }
}
class Student {
    String id;
    List<Integer> grades;

    public Student(String id, List<Integer> grades) {
        this.id = id;
        this.grades = grades;
    }

    public static Student create(String line) {
        String[] parts = line.split("\\s+");
        String id = parts[0];
        List<Integer> grades = Arrays.stream(parts).skip(1).map(Integer::parseInt).collect(Collectors.toList());
        return new Student(id, grades);
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", grades=" + grades +
                '}';
    }

}

class RuleProcessor{

    public static <T,K> void process(List<T> inputs, List<Rule<T, K>> rules) {
        inputs.forEach(i->{
            System.out.println("Input: "+i);
            rules.forEach(r->{
                Optional<K> res = r.apply(i);
                if(res.isEmpty())
                    System.out.println("Condition not met");
                else
                    System.out.println("Result: "+res.get());
            });

        });
    }
}

public class RuleTester {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int testCase = Integer.parseInt(sc.nextLine());

        if (testCase == 1) { //Test for String,Integer
            List<Rule<String, Integer>> rules = new ArrayList<>();

            /*
            TODO: Add a rule where if the string contains the string "NP", the result would be index of the first occurrence of the string "NP"
            * */
            rules.add(new Rule<>(r->r.contains("NP"), f->f.indexOf("NP")));


            /*
            TODO: Add a rule where if the string starts with the string "NP", the result would be length of the string
            * */
            rules.add(new Rule<>(r->r.startsWith("NP"), f->f.length()));


            List<String> inputs = new ArrayList<>();
            while (sc.hasNext()) {
                inputs.add(sc.nextLine());
            }

            RuleProcessor.process(inputs, rules);


        } else { //Test for Student, Double
            List<Rule<Student, Double>> rules = new ArrayList<>();

            //TODO Add a rule where if the student has at least 3 grades, the result would be the max grade of the student
            rules.add(new Rule<>(r->r.grades.size()>=3, f->f.grades.stream().max(Integer::compare).get().doubleValue()));


            //TODO Add a rule where if the student has an ID that starts with 20, the result would be the average grade of the student
            //If the student doesn't have any grades, the average is 5.0
            rules.add(new Rule<>(r->r.id.startsWith("20"), f->f.grades.stream().mapToDouble(i->i).average().orElse(5.0)));


            List<Student> students = new ArrayList<>();
            while (sc.hasNext()){
                students.add(Student.create(sc.nextLine()));
            }

            RuleProcessor.process(students, rules);
        }
    }
}

