package z2_alt;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class ResettableIterator<E> implements Iterator<E> {
    private List<E> list;
    private int pos;

    ResettableIterator(List<E> aList){
        list = aList;
        pos = 0;
    }

    public boolean hasNext(){
        if(list == null){
            return false;
        }
        return pos < list.size();
    }

    public E next(){
        if(hasNext()){
            return list.get(pos++);
        }
        throw new NoSuchElementException();
    }

    public void reset(){
        pos = 0;
    }
}
