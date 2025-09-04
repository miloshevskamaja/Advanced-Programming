package aud6.math;

import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Random;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

public class GenericMathOperationsTest {

    public static String statistics(List<? extends Number> numbers){
        //first way
        //DoubleSummaryStatistics doubleSummaryStatistics=new DoubleSummaryStatistics();
        //numbers.stream().forEach(i-> doubleSummaryStatistics.accept(i.doubleValue()));

        //second way
        DoubleSummaryStatistics doubleSummaryStatistics =
                numbers.stream()
                        .mapToDouble(i->i.doubleValue())
                        .summaryStatistics();


        double standardDeviation = 0;
        for(Number n:numbers) {
            standardDeviation += (n.doubleValue() - doubleSummaryStatistics.getAverage()) * (n.doubleValue() - doubleSummaryStatistics.getAverage());
        }

        double finalStandardDeviation = Math.sqrt(standardDeviation / numbers.size());

        return String.format("Min: %.2f\n Max: %.2f\n Average: %.2f\n Standard deviation: %.2f\n Count: %d\n Sum: %.2f",
                doubleSummaryStatistics.getMin(),
                doubleSummaryStatistics.getMax(),
                doubleSummaryStatistics.getAverage(),
                finalStandardDeviation,
                doubleSummaryStatistics.getCount(),
                doubleSummaryStatistics.getSum());
    }

    public static void main(String[] args) {
        List<Integer> integers=new ArrayList<>();
        Random random=new Random();

        IntStream.range(0,100000)
                .forEach(i-> integers.add(random.nextInt(100)+1));
       /* for(int i=0;i<100000;i++){
            integers.add(random.nextInt(100)+1);
        }*/

        List<Double> doubles=new ArrayList<>();

        IntStream.range(0,100000)
                .forEach(i->doubles.add(random.nextDouble()*100.0));

        /*for(int i=0;i<100000;i++){
            doubles.add(random.nextDouble() * 100.0);
        }*/
        System.out.println(statistics(integers));
        System.out.println(statistics(doubles));

    }
}
