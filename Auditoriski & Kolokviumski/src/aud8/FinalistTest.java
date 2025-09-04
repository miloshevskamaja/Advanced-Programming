package aud8;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class InvalidPickerArguments extends Exception{
    public InvalidPickerArguments(String msg) {
        super(msg);
    }
}
class FinalistPicker{
    int finallists;
    static Random RANDOM= new Random();

    public FinalistPicker(int finallists) {
        this.finallists = finallists;
    }

    public List<Integer> pick(int n) throws InvalidPickerArguments {
        if(n>finallists){
            throw new InvalidPickerArguments("The number n cannot exceed the number of arguments");
        }
        if(n<=0){
            throw  new InvalidPickerArguments("The number n must be a positive number");
        }

        List<Integer> pickedFinalists=new ArrayList<>();

        while(pickedFinalists.size()!=n){
            int pick=RANDOM.nextInt(finallists)+1;

            if(!pickedFinalists.contains(pick))
                pickedFinalists.add(pick);
        }
        return pickedFinalists;

    }
}

public class FinalistTest {
    public static void main(String[] args) {
        FinalistPicker picker = new FinalistPicker(5);
        try {
            System.out.println(picker.pick(3));
        } catch (InvalidPickerArguments e) {
            System.out.println(e.getMessage());
        }
    }
}
