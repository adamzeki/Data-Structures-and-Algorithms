package z3;

import java.util.Iterator;

public class Main {
    public static void main(String []args){
        Iterator it = new Fibbo(10);
        while(it.hasNext()){
            System.out.print(it.next() + " ");
        }
        //it.next();
    }
}
