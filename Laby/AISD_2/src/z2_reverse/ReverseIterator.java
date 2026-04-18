package z2_reverse;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class ReverseIterator<E> implements Iterator<E> {
    private int pos;
    private List<E> list;

    ReverseIterator(List<E> aList){
        list = aList;
    }

    public boolean hasNext(){
        if(list == null){
            return false;
        }
        return pos < list.size();
    }

    public boolean hasPrev(){
        return pos > 0;
    }

    public E next(){
        if(hasNext()){
            return list.get(pos++);
        }
        throw new NoSuchElementException();
    }

    public E prev(){
        if(hasPrev()){
            return list.get(--pos);
        }
        throw new NoSuchElementException();
    }
}
