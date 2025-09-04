package Lab5.zad2;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;

class TermFrequency{

    Map<String, Integer> wordFrequency;
    public TermFrequency(InputStream inputStream, String[] stopWords) {
        this.wordFrequency = new TreeMap<>();
        Scanner scanner=new Scanner(inputStream);

        while(scanner.hasNext()){
            String word = scanner.next();
            word = word.toLowerCase().replace(',', ' ').replace('.', ' ').trim();
            List<String> stops = Arrays.asList(stopWords);
            if(!stops.contains(word) && !word.isEmpty()) {
                if (!wordFrequency.containsKey(word)) {
                    wordFrequency.put(word, 1);
                } else {
                    wordFrequency.put(word, wordFrequency.get(word) + 1);
                }
            }

        }
    }
    public int countTotal(){
        //wordFrequency.entrySet().stream().mapToInt(entry->entry.getValue()).sum();
        return wordFrequency.values().stream().mapToInt(i->i).sum();
    }
    public int countDistinct(){
        return wordFrequency.keySet().size();
    }
    public List<String> mostOften(int k){
        return wordFrequency.entrySet().stream()
                .sorted(Comparator.comparing(Map.Entry<String,Integer>::getValue).reversed()
                        .thenComparing(Comparator.comparing(Map.Entry<String,Integer>::getKey)))
                .limit(k)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}

public class TermFrequencyTest {
    public static void main(String[] args) throws FileNotFoundException {
        String[] stop = new String[] { "во", "и", "се", "за", "ќе", "да", "од",
                "ги", "е", "со", "не", "тоа", "кои", "до", "го", "или", "дека",
                "што", "на", "а", "но", "кој", "ја" };
        TermFrequency tf = new TermFrequency(System.in,
                stop);
        System.out.println(tf.countTotal());
        System.out.println(tf.countDistinct());
        System.out.println(tf.mostOften(10));
    }
}
// vasiot kod ovde
