package z2_alt;
import java.util.ArrayList;
import java.util.Iterator;

public class Zad2_alt {
    public static void main(String [] args){
        ArrayList<Integer> al = new ArrayList<Integer>();
        al.add(1); al.add(2); al.add(3); al.add(4);
        ArrayList<String> al2 = new ArrayList<String>();
        al2.add("a");
        ArrayList<String> al3 = new ArrayList<String>();

        ShiftIterator<Integer> sit = new ShiftIterator<Integer>(new ResettableIterator<Integer>(al));
        ShiftIterator<String> sit2 = new ShiftIterator<String>(new ResettableIterator<String>(al2));
        ShiftIterator<String> sit3 = new ShiftIterator<String>(new ResettableIterator<String>(al3));
        ShiftIterator<String> sit4 = new ShiftIterator<String>(new ResettableIterator<String>(null));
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
