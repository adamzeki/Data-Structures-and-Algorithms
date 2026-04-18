package z6;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayIterator<E> implements Iterator<E> {
    private E []array;
    private int pos=0;

    ArrayIterator(E [] anArray){
        array=anArray;
    }

    public boolean hasNext(){
        return pos < array.length;
    }

    public E next() throws NoSuchElementException {
        if(hasNext()){
            return array[pos++];
        }
        throw new NoSuchElementException();
    }

    public void remove(){

    }
}
