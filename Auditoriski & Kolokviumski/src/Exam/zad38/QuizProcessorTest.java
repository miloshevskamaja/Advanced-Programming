package Exam.zad38;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
import java.util.stream.Collectors;

class InvalidNumberException extends Exception{
    public InvalidNumberException() {
        super("A quiz must have same number of correct and selected answers");
    }
}
class Quiz{
    String index;
    List<String> correctAnswers;
    List<String> studentAnswers;

    public Quiz(String index, List<String> correctAnswers, List<String> studentAnswers) {
        this.index = index;
        this.correctAnswers = correctAnswers;
        this.studentAnswers = studentAnswers;
    }
    public static Quiz createQuiz(String line) throws InvalidNumberException {
        String[] parts = line.split(";");
        String index = parts[0];
        List<String> correct = Arrays.stream(parts[1].split(",")).collect(Collectors.toList());
        List<String> answered = Arrays.stream(parts[2].split(",")).collect(Collectors.toList());
        if(correct.size()!=answered.size())
            throw new InvalidNumberException();
        return new Quiz(index, correct, answered);
    }

    public  double calculatePoints(){
        double points=0.0;
        for(int i=0;i<studentAnswers.size();i++){
            if(studentAnswers.get(i).equals(correctAnswers.get(i)))
                points+=1;
            else points-=0.25;
        }
        return points;
    }

    public String getIndex() {
        return index;
    }
}
class QuizProcessor{
    public static Map<String, Double> processAnswers(InputStream is){
        BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(is));
        List<Quiz> quizes= bufferedReader.lines().map(l-> {
            try {
                return Quiz.createQuiz(l);
            } catch (InvalidNumberException e) {
                System.out.println(e.getMessage());
                return null;
            }
        }).collect(Collectors.toList());

        quizes=quizes.stream().filter(Objects::nonNull).collect(Collectors.toList());

        Map<String, Double> result=new LinkedHashMap<>();
        quizes.stream().forEach(q->result.put(q.getIndex(),q.calculatePoints()));

        return result;
    }
}

public class QuizProcessorTest {
    public static void main(String[] args) {
        QuizProcessor.processAnswers(System.in).forEach((k, v) -> System.out.printf("%s -> %.2f%n", k, v));
    }
}