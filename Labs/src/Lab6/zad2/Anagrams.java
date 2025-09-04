package Lab6.zad2;

import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;

class Word{
    String word;

    public Word(String word) {
        this.word = word;
    }
    public int length(){
        return word.length();
    }

    public boolean isAnagramTo(Word other){
        if(word.length()!=other.length())
            return false;

        char [] word1 = word.toCharArray();
        char [] word2 = other.word.toCharArray();

        Arrays.sort(word1);
        Arrays.sort(word2);

        return  Arrays.equals(word1,word2);
    }

    @Override
    public String toString() {
        return word;
    }

    public String getWord() {
        return word;
    }
}

public class Anagrams {


    public static void main(String[] args) {
        findAll(System.in);
    }

    public static void findAll(InputStream inputStream) {
        Map<Word, List<Word>> anagrams = new LinkedHashMap<>();
        Scanner scanner = new Scanner(inputStream);
        while(scanner.hasNext()) {
            Word word = new Word(scanner.nextLine());
                if (!anagrams.isEmpty() && anagrams.keySet().stream().anyMatch(w -> w.isAnagramTo(word))){
                    Word anagram =  anagrams.keySet().stream().filter(w-> w.isAnagramTo(word)).findFirst().get();
                    anagrams.get(anagram).add(word);
                } else{
                    anagrams.put(word, new ArrayList<>());
                    anagrams.get(word).add(word);
                }
        }

        anagrams.values().stream()
                .filter(gr -> gr.size() >=5)
                .forEach(gr-> {
                    gr.stream()
                            .map(Word::getWord)
                            .sorted()
                            .forEach(w-> System.out.print(w+" "));
                    System.out.println();
                });
    }
}
