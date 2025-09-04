package aud6.box;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Box<E extends Drawable> {
    private List<E> elements;
    public static Random random=new Random();

    public Box(){
        this.elements=new ArrayList<>();
    }

    public void add(E element){
        elements.add(element);
    }

    public boolean isEmplty(){
        return elements.isEmpty();
    }

    public E draw(){
        if(isEmplty()) return null;

        return elements.remove(random.nextInt(elements.size()));
    }


}
