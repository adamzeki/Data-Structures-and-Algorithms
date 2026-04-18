package z2;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class ShiftIterator<E> implements Iterator<E> {

    private Iterator<E> it;
    private int shift;
    private int pos;
    ArrayList<E> arrList;
    public ShiftIterator(Iterator<E> iterator){
        it=iterator;
        arrList = new ArrayList<E>();
        pos=0;
        shift=1;
    }

    public boolean hasNext(){
        if(it == null){
            return false;
        }
        return it.hasNext() || shift < arrList.size() - 1;
    }

    public E next(){
        if(it.hasNext()){
            arrList.add(it.next());
            if(!it.hasNext()){
                pos=0;
                return arrList.get(arrList.size() - 1);
            }
            return arrList.get(pos++);
        }
        else if(hasNext()){
            if(shift + pos == arrList.size()){
                shift++;
                pos=0;
            }

            return arrList.get(shift + pos++);
        }
        throw new NoSuchElementException("Out of bounds in ShiftIterator");
    }
}