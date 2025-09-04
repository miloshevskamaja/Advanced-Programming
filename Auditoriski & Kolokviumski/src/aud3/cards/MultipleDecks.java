package aud3.cards;

import java.util.Arrays;

public class MultipleDecks {
    private Deck[] decks;

    public MultipleDecks(int numOfDecks){
        decks = new Deck[numOfDecks];
        for(int i=0;i<numOfDecks;i++){
            decks[i]=new Deck();
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for(Deck deck: decks){
            stringBuilder.append(deck.toString());
            stringBuilder.append("\n");
        }
        return stringBuilder.toString();
    }

    public static void main(String[] args) {
        MultipleDecks multipleDecks = new MultipleDecks(3);
        System.out.println(multipleDecks);
    }
}
