package testing;

import java.util.ArrayList;
import java.util.Arrays;

public class MainT {
    public static void main(String []args){
        ArrayList<Integer> al = new ArrayList<>(Arrays.asList(1, 4, 2, 9, 14, 18, 37, 52, 13, 14, 100, 0));

        MergeSortIt msi = new MergeSortIt(al);
        QS qs = new QS(al, new RandomPivot());
        al = msi.sort();
        System.out.println(al);
        al = qs.sort();
        System.out.println(al);
    }
}
