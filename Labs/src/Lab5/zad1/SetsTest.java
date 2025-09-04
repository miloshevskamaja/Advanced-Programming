package Lab5.zad1;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

class Student{
    String id;
    List<Integer> grades;

    public Student(String id, List<Integer> grades) {
        this.id = id;
        this.grades = grades;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", grades=" + grades +
                '}';
    }

    public int numOfPassedExams(){
        return (int) grades.stream().filter(g->g>=6).count();
    }
    public double averageGrade(){
        return grades.stream().mapToDouble(i->i).average().getAsDouble();
    }

//    @Override
//    public boolean equals(Object object) {
//        if (this == object) return true;
//        if (object == null || getClass() != object.getClass()) return false;
//        Student student = (Student) object;
//        return Objects.equals(id, student.id);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(id);
//    }

    public String getId() {
        return id;
    }

}

class StudentAlreadyExistsException extends Exception{
    public StudentAlreadyExistsException(String id) {
        super(String.format("Student with ID %s already exists",id));
    }
}
class Faculty{
    //Set<Student> students;
    Map<String, List<Integer>> studentsList;

    public Faculty() {
        //students=new HashSet<>();
        studentsList=new HashMap<>();
    }

    public void addStudent(String id, List<Integer> grades) throws StudentAlreadyExistsException {
//        Student student=new Student(id,grades);
//        if(students.contains(student))
//            throw new StudentAlreadyExistsException(id);
//        students.add(new Student(id,grades));

        if(studentsList.containsKey(id))
            throw new StudentAlreadyExistsException(id);
        studentsList.put(id,grades);
    }
    public void addGrade(String id, int grade){
        studentsList.get(id).add(grade);
    }
    public Set<Student> getStudentsSortedByAverageGrade(){
        Comparator<Student> comparator = Comparator.comparing(Student::averageGrade).thenComparing(Student::numOfPassedExams).thenComparing(Student::getId).reversed();
        return studentsList.entrySet().
                stream()
                .map(entry->new Student(entry.getKey(), entry.getValue()))
                .collect(Collectors.toCollection(()-> new TreeSet<>(comparator)));
    }
    public Set<Student> getStudentsSortedByCoursesPassed(){
        Comparator<Student> comparator = Comparator.comparing(Student::numOfPassedExams).thenComparing(Student::averageGrade).thenComparing(Student::getId).reversed();
        return studentsList.entrySet()
                .stream().map(entry -> new Student(entry.getKey(),entry.getValue()))
                .collect(Collectors.toCollection(()->new TreeSet<>(comparator)));
    }

}

public class SetsTest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Faculty faculty = new Faculty();

        while (true) {
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            String[] tokens = input.split("\\s+");
            String command = tokens[0];

            switch (command) {
                case "addStudent":
                    String id = tokens[1];
                    List<Integer> grades = new ArrayList<>();
                    for (int i = 2; i < tokens.length; i++) {
                        grades.add(Integer.parseInt(tokens[i]));
                    }
                    try {
                        faculty.addStudent(id, grades);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "addGrade":
                    String studentId = tokens[1];
                    int grade = Integer.parseInt(tokens[2]);
                    faculty.addGrade(studentId, grade);
                    break;

                case "getStudentsSortedByAverageGrade":
                    System.out.println("Sorting students by average grade");
                    Set<Student> sortedByAverage = faculty.getStudentsSortedByAverageGrade();
                    for (Student student : sortedByAverage) {
                        System.out.println(student);
                    }
                    break;

                case "getStudentsSortedByCoursesPassed":
                    System.out.println("Sorting students by courses passed");
                    Set<Student> sortedByCourses = faculty.getStudentsSortedByCoursesPassed();
                    for (Student student : sortedByCourses) {
                        System.out.println(student);
                    }
                    break;

                default:
                    break;
            }
        }

        scanner.close();
    }
}
