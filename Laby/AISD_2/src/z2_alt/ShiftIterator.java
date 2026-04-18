package z2_alt;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ShiftIterator<E> implements Iterator<E> {
    private int shift;
    private int size=0;
    private ResettableIterator<E> it;

    ShiftIterator(ResettableIterator<E> rit){
        it = rit;
        shift=0;
        /*while(it.hasNext()){
            size++;
            it.next();
        }
        it.reset();*/
    }

    public boolean hasNext(){
        if(it == null){
            return false;
        }
        return shift < size - 1 || it.hasNext();
    }

    public E next(){
        if(shift == 0){
            if(it.hasNext()){
                size++;
                return it.next();
            }
            else{
                shift++;
                it.reset();
                skip(it, shift);
                return it.next();
            }
        }
        else if(hasNext()){
            if(it.hasNext()){
                return it.next();
            }
            else{
                shift++;
                it.reset();
                skip(it, shift);
                return it.next();
            }
        }
        throw new NoSuchElementException();
    }

    public void skip(Iterator<E> iter, int x){
        for(int i = 0; i < x; i++){
            iter.next();
        }
    }
}
