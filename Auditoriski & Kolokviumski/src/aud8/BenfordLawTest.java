package aud8;


import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;


class Counter{
    int [] countingArray;

    public Counter() {
        this.countingArray = new int[10];
    }
    public void addToCounter(int digit){
        countingArray[digit]++;
    }

    @Override
    public String toString() {
         /*int sum=0;
        for(int i=1;i<countingArray.length;i++){
            sum+=countingArray[i];
        }

         */

        int sum=Arrays.stream(countingArray).sum();

        /*
        StringBuilder stringBuilder=new StringBuilder();
        for(int i=1;i<countingArray.length;i++){
            stringBuilder.append(String.format("%d: %.2f\n",i,countingArray[i]*100.0/sum));
        }
        return stringBuilder.toString();

         */

        return IntStream.range(1,10)
                .mapToObj(i->String.format("%d: %.2f\n",i,countingArray[i]*100.0/sum))
                .collect(Collectors.joining());


    }
}

class BenfordLawExperiment{


    List<Integer> numbers;
    Counter counter;

    public BenfordLawExperiment() {
        this.numbers = new ArrayList<>();
        counter=new Counter();
    }

    public void readData(InputStream in) throws IOException {
        //first way
//        Scanner sc=new Scanner(in);
//        while(sc.hasNext()){
//            int number=sc.nextInt();
//            numbers.add(number);
//        }

        BufferedReader br= new BufferedReader(new InputStreamReader(in));

        //second way
       // br.lines().map(line->Integer.parseInt(line)).forEach(num->numbers.add(num));


        //third way + added not to have empty lines
       numbers=br.lines().filter(line->!line.equals("")).map(line->Integer.parseInt(line)).collect(Collectors.toList());
        br.close();


    }

    public void conductExperiment(){
        numbers.stream()
                .map(i->getFirstDigit(i))
                .forEach(firstDigit->counter.addToCounter(firstDigit));
    }

    private int getFirstDigit(Integer number) {
        while(number>=10){
            number/=10;
        }
        return number;
    }

    @Override
    public String toString() {
        return counter.toString();
    }
}
public class BenfordLawTest {
    public static void main(String[] args) {
        BenfordLawExperiment experiment=new BenfordLawExperiment();
        try {
            experiment.readData(new FileInputStream("D:\\III\\Advanced Programming\\Auditoriski\\src\\aud8\\proba"));
           // System.out.println(experiment);
            experiment.conductExperiment();
            System.out.println(experiment);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
