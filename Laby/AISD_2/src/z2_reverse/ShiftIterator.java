package z2_reverse;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ShiftIterator<E> implements Iterator<E> {
    private int shift;
    private int pos;
    private int size;
    private ReverseIterator<E> rit;

    ShiftIterator(ReverseIterator<E> aRit){
        rit = aRit;
        pos = 0;
        shift = 0;
    }

    public boolean hasNext(){
        if(rit == null){
            return false;
        }
        return shift < size - 1 || rit.hasNext();
    }

    public E next(){
        if(shift == 0){
            if(rit.hasNext()){
                size++;
                return rit.next();
            }
            else{
                shift++;
                rewind(rit, shift);
                return rit.next();
            }
        }
        else if(hasNext()){
            if(rit.hasNext()){
                return rit.next();
            }
            else{
                shift++;
                rewind(rit, shift);
                return rit.next();
            }
        }
        throw new NoSuchElementException();
    }

    public void rewind(ReverseIterator<E> iter, int x){
        for(int i=0; i < size - x; i++){
            iter.prev();
        }
    }
}
