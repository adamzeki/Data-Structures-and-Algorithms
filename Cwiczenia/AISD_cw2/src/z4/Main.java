package z4;
import java.util.Iterator;
public class Main {
    public static void main(String []args){
        Iterator<Integer> it1 = new SideIterator<Integer>(new Integer[]{100, 200, 300, 400, 500});
        Iterator<Integer> it2 = new SideIterator<Integer>(new Integer[]{10, 11, 12, 13, 14, 15, 16, 17});
        Iterator<String> it3 = new SideIterator<String>(new String[]{"a", "b", "c"});
        Iterator<String> it4 = new SideIterator<String>(new String[]{"A", "B", "C"});
        Iterator<Integer> mit = new MainIterator<Integer>(it1, it2);
        Iterator<String> mits = new MainIterator<String>(it3, it4);

        while(mit.hasNext()){
            System.out.print(mit.next() + " ");
        }
        System.out.println();
        while(mits.hasNext()){
            System.out.print(mits.next() + " ");
        }
    }
}
