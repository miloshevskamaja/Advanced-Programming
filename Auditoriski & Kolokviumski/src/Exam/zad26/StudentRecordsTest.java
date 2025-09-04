package Exam.zad26;

import java.io.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * January 2016 Exam problem 1
 */

class Student{
    String id;
    String category;
    List<Integer> grades;

    public Student(String id, String category, List<Integer> grades) {
        this.id = id;
        this.category = category;
        this.grades = grades;
    }

    public String getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }

    public List<Integer> getGrades() {
        return grades;
    }
    public static Student createStudent(String line){
        String[] parts = line.split("\\s+");
        String id = parts[0];
        String category = parts[1];
        List<Integer> grades = new ArrayList<>();
        for(int i=2;i<parts.length;i++)
            grades.add(Integer.parseInt(parts[i]));

        return new Student(id,category,grades);
    }
    public double getAverage(){
        return grades.stream().mapToDouble(i->i).average().getAsDouble();
    }

    @Override
    public String toString() {
        return String.format("%s %.2f", id,getAverage());
    }

    public int getNumOfGrade(int grade){
        return (int) grades.stream().filter(g->g==grade).count();
    }
}

class StudentRecords{

    Set<Student> students;
    Map<String, Set<Student>> studentsByCategory;
    Map<String, Map<Integer,Long>> studentsDistribution;

    public StudentRecords() {
        this.students = new TreeSet<>(Comparator.comparing(Student::getCategory));
    }

    public int readRecords(InputStream inputStream){
        BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(inputStream));

        students = bufferedReader.lines()
                .map(line->Student.createStudent(line))
                .collect(Collectors.toSet());

        return students.size();
    }

    public void writeTable(OutputStream outputStream){
        PrintWriter printWriter=new PrintWriter(outputStream);
        studentsByCategory = students.stream().collect(Collectors.groupingBy(
                s->s.getCategory(),
                ()->new TreeMap<>(),
                Collectors.toCollection(()->new TreeSet<>(Comparator.comparing(Student::getAverage).reversed().thenComparing(Student::getId)))
        ));
        studentsByCategory.entrySet().stream().forEach(s->{
            printWriter.println(s.getKey());
            s.getValue().forEach(sm->printWriter.println(sm.toString()));
        });
        printWriter.flush();
    }
    public String printStar(long n){
        StringBuilder sb=new StringBuilder();
        long num = n/10;
        long ostatok = n%10;
        for(int i=0;i<num;i++){
            sb.append("*");
        }
        if(ostatok!=0){
            sb.append("*");
        }
        return sb.toString();
    }
    public void writeDistribution(OutputStream outputStream){
        Comparator<Student> comparator = Comparator.comparing(s->s.getNumOfGrade(10));
        PrintWriter printWriter=new PrintWriter(outputStream);

//         studentsByCategory.entrySet().stream().forEach(e -> e.getValue()
//                .stream()
//                .map(Student::getGrades)
//                .flatMap(List::stream)
//                .collect(Collectors.groupingBy(
//                        Function.identity(),
//                        Collectors.counting()
//                ))
//        );
         studentsDistribution = studentsByCategory.entrySet().stream()
                 .collect(Collectors.toMap(
                         Map.Entry::getKey,
                         e->e.getValue()
                                 .stream()
                                 .map(Student::getGrades)
                                 .flatMap(List::stream)
                                 .collect(Collectors.groupingBy(
                                         Function.identity(),
                                         Collectors.counting()
                                 ))
                 ));
         studentsDistribution.entrySet().stream()
                 .sorted((e1, e2)-> Long.compare(e2.getValue().getOrDefault(10,0L),e1.getValue().getOrDefault(10,0L)))
                 .forEach(e->{
             printWriter.println(e.getKey());
             e.getValue().entrySet().stream().forEach(d->{
                     printWriter.print(String.format("%2d ",d.getKey()));
                    printWriter.print("| ");
                    printWriter.print(printStar(d.getValue()));
                    printWriter.print("(");
                    printWriter.print(d.getValue());
                    printWriter.print(")");
                    printWriter.println();
             });
                 }

         );

         printWriter.flush();



    }







}
public class StudentRecordsTest {
    public static void main(String[] args) {
        System.out.println("=== READING RECORDS ===");
        StudentRecords studentRecords = new StudentRecords();
        int total = studentRecords.readRecords(System.in);
        System.out.printf("Total records: %d\n", total);
        System.out.println("=== WRITING TABLE ===");
        studentRecords.writeTable(System.out);
        System.out.println("=== WRITING DISTRIBUTION ===");
        studentRecords.writeDistribution(System.out);
    }
}

// your code here