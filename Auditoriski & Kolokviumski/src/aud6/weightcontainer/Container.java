package aud6.weightcontainer;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Container<T extends Weightable>  {
    private List<T> elements;

    public Container() {
        this.elements=new ArrayList<>();
    }

    public void addElement(T element){
        elements.add(element);
    }

    public List<T> lighterThan(T element){
       return elements.stream()
                .filter(i->i.compareTo(element)<0)
                .collect(Collectors.toList());
    }

    public List<T> between(T element1, T element2){
        return elements.stream()
                .filter(i->i.compareTo(element1)>0 && i.compareTo(element2)<0)
                .collect(Collectors.toList());
    }

    public double containerSum(){
        return elements.stream().mapToDouble(i->i.getWeight()).sum();
    }
    public int compareTo(Container<? extends Weightable> container2){
        return Double.compare(this.containerSum(), container2.containerSum());
    }
}
