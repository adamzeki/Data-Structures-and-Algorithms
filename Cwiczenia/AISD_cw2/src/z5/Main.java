package z5;
import java.util.Iterator;

public class Main {
    public static void main(String []args){
        Iterator<Integer> it = new PrimeIterator(new BaseIterator(50));
        while(it.hasNext()){
            int x = it.next();
            if(it.hasNext()){
                System.out.print(x + " ");
            }
        }
    }
}
