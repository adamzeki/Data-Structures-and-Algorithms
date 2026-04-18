package z2;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class TableIterator<E> implements Iterator<E> {
    private E array[];
    private int pos = 0;

    public TableIterator(E prevArray[]){
        if(prevArray == null){
            throw new IllegalArgumentException("Null array given as the argument");
        }
        array = prevArray;
    }

    public boolean hasNext() {
        if(array == null){
            return false;
        }
        return pos < array.length;
    }

    public E next(){
        if(hasNext()){
            return array[pos++];
        }
        else{
            throw new NoSuchElementException();
        }
    }
}
