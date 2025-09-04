package Lab4_2.zad3;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

class SuperString{
    LinkedList<String> list;

    public SuperString() {
        this.list=new LinkedList<>();
    }
    public void append(String s){
        list.add(s);
    }
    public void insert(String s){
        list.addFirst(s);
    }
    public boolean contains(String s){
        String word = toString();
        return word.contains(s);
    }
    public void reverse(){
        Collections.reverse(list);
        ListIterator<String> it = list.listIterator();
        while(it.hasNext()){
            String s =it.next();
            it.set(new StringBuilder(s).reverse().toString());
        }

    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for(String s:list){
            sb.append(s);
        }
        return sb.toString();
    }
//    public void removeLast(int k){
//        if(k==0)
//            return;
//        int ind = list.size()-k;
//        IntStream.range(ind,list.size()).forEach(i->list.remove(i));
//    }

    public void removeLast(int k){
        if(k<=0)
            return;
        if(k>=list.size()){
            list.clear();
        } else{
            list = new LinkedList<>(list.subList(0, list.size()-k));
        }
    }
}

public class SuperStringTest {

    public static void main(String[] args) {
        Scanner jin = new Scanner(System.in);
        int k = jin.nextInt();
        if (  k == 0 ) {
            SuperString s = new SuperString();
            while ( true ) {
                int command = jin.nextInt();
                if ( command == 0 ) {//append(String s)
                    s.append(jin.next());
                }
                if ( command == 1 ) {//insert(String s)
                    s.insert(jin.next());
                }
                if ( command == 2 ) {//contains(String s)
                    System.out.println(s.contains(jin.next()));
                }
                if ( command == 3 ) {//reverse()
                    s.reverse();
                }
                if ( command == 4 ) {//toString()
                    System.out.println(s);
                }
                if ( command == 5 ) {//removeLast(int k)
                    s.removeLast(jin.nextInt());
                }
                if ( command == 6 ) {//end
                    break;
                }
            }
        }
    }

}
