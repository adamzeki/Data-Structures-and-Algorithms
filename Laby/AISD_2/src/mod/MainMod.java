package mod;
import java.util.ArrayList;
import java.util.Iterator;

public class MainMod {
    public static void main(String []args){
        ArrayList<Double> al = new ArrayList<Double>();
        al.add(1.5D); al.add(4.6D); al.add(9.75D); al.add(11.2D);

        ArrayList<Double> al2 = new ArrayList<Double>();
        al2.add(1D); al2.add(2D); al2.add(3D); al2.add(4D);

        ArrayList<Double> al3 = new ArrayList<Double>();

        AccumulatingIterator<Double> acit = new AccumulatingIterator<Double>(al.iterator());
        AccumulatingIterator<Double> acit2 = new AccumulatingIterator<Double>(al2.iterator());
        AccumulatingIterator<Double> acit3 = new AccumulatingIterator<Double>(al3.iterator());
        AccumulatingIterator<Double> acit4 = new AccumulatingIterator<Double>(null);

        while(acit.hasNext()){
            System.out.printf("%.4f", acit.next());
            System.out.print(" ");
        }
        System.out.println();
        while(acit2.hasNext()){
            System.out.printf("%.4f", acit2.next());
            System.out.print(" ");
        }
        System.out.println();
        while(acit3.hasNext()){
            System.out.printf("%.4f", acit3.next());
            System.out.print(" ");
        }
        System.out.println();
        while(acit4.hasNext()){
            System.out.printf("%.4f", acit4.next());
            System.out.print(" ");
        }
        System.out.println();
    }
}
