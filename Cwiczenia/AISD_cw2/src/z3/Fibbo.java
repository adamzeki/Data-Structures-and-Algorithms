package z3;
import java.util.Iterator;
public class Fibbo implements Iterator{
    private int a=1;
    private int b=0;
    private int n;

    Fibbo(int n){
        this.n=n;
    }

    public boolean hasNext(){
        return n>=0;
    }

    public Integer next(){
        if(hasNext()){
            int t = a + b;
            b = a;
            a = t;
            n--;
            return b;
        }
        else{
            throw new OutOfBoundsException("Sequence already finished");
        }
    }
}
