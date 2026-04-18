package mod;
import java.util.Iterator;
import java.lang.Integer.*;
public class AccumulatingIterator<E extends Double> implements Iterator<E>{
    private double sum;
    private Iterator<E> it;

    AccumulatingIterator(Iterator<E> iterator){
        it = iterator;
        sum = 0;
    }

    public boolean hasNext(){
        if(it == null){
            return false;
        }
        return it.hasNext();
    }

    public E next(){
        E nextElement = it.next();
        sum += nextElement.doubleValue();
        return (E) (Double) sum;
    }
}
