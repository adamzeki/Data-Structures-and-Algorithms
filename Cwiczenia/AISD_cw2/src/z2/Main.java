package z2;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        Iterator it = new SequenceGenerator(5, 10);
        while(it.hasNext()){
            System.out.print(it.next() + " ");
        }
        System.out.print(it.next());
    }
}