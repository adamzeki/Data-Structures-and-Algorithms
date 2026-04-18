package z2;
import java.util.Iterator;

public class Zad2 {
    public static void main(String []args){
        Integer array [] = {1, 2, 3, 4};
        String sbapi [] = {"a"};
        Integer arr2 [] = {};

        Iterator<Integer> it = new TableIterator<Integer>(array);
        ShiftIterator<Integer> sit = new ShiftIterator<Integer>(it);

        Iterator<String> it2 = new TableIterator<String>(sbapi);
        ShiftIterator<String> sit2 = new ShiftIterator<String>(it2);

        Iterator<Integer> it3 = new TableIterator<Integer>(arr2);
        ShiftIterator<Integer> sit3 = new ShiftIterator<Integer>(it3);

        Iterator<Integer> it4 = null;
        ShiftIterator<Integer> sit4 = new ShiftIterator<>(it4);

        while(sit.hasNext()){
            System.out.print(sit.next() + " ");
        }
        System.out.println();
        while(sit2.hasNext()){
            System.out.print(sit2.next() + " ");
        }
        System.out.println();
        while(sit3.hasNext()){
            System.out.print(sit3.next() + " ");
        }
        System.out.println();
        while(sit4.hasNext()){
            System.out.print(sit4.next() + " ");
        }
    }
}
