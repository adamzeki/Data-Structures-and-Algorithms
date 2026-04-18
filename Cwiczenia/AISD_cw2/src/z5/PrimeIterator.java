package z5;
import java.util.Iterator;

public class PrimeIterator implements Iterator<Integer> {
    private int n;
    private boolean bHasNext=true;
    private Iterator<Integer> iter;
    private int elemNext=0;

    public PrimeIterator(Iterator<Integer> iterator){
        iter=iterator;
        findNextValid();
    }

    public boolean hasNext(){
        return bHasNext;
    }

    public Integer next(){
        findNextValid();
        return elemNext;
    }

    public void findNextValid(){
        while(iter.hasNext()){
            elemNext=iter.next();
            if(prime(elemNext)){
                return;
            }
        }
        bHasNext=false;
        elemNext=-1;
    }

    public boolean prime(int x){
        for(int i=2; i*i<=x; i++){
            if(x!=2 && x%i==0){
                return false;
            }
        }
        return true;
    }
}
