package lab2.contacts;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Faculty {
    private String name;
    private Student[] students;

    public Faculty(String name, Student[] students) {
        this.name = name;
        this.students=students;
    }
    public int countStudentsFromCity(String cityName){
        int num=0;
        for(Student s :students){
            if(s.getCity().equals(cityName))
                num++;
        }
        return num;
    }
    public Student getStudent(long index){
        Student student=null;
        for(Student s :students){
           if(s.getIndex()==index)
               student=s;
        }
        return student;
    }
    public double getAverageNumberOfContacts(){
        int size=0;
        int number=0;
        for(Student s :students){
            size+=s.getContactList().size();
            number++;
        }
        return (double)size/number;
    }

    public Student getStudentWithMostContacts(){
        return Arrays.stream(students).max(Comparator.comparingInt((Student s) ->s.getContactList().size())
                        .thenComparingLong(s->s.getIndex())).orElse(null);
    }

    @Override
    public String toString() {
        return "{\"fakultet\":\"" +
                name +
                "\", \"studenti\":" +
                Arrays.toString(students) +
                "}";
    }
}
