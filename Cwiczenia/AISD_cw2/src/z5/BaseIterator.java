package z5;
import java.util.Iterator;
public class BaseIterator implements Iterator<Integer> {
    private int i=1;
    private int n;

    BaseIterator(int n){
        this.n=n;
    }

    public boolean hasNext(){
        return i <= n;
    }

    public Integer next(){
        if(hasNext()){
            return i++;
        }
        return -1;
    }
}
