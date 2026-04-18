package z4;
import java.util.Iterator;
public class SideIterator<E> implements Iterator<E> {
    private E array [];
    private int pos=0;
    SideIterator(E anArray[]){
        array = anArray;
    }

    public boolean hasNext(){
        return pos < array.length;
    }

    public E next(){
        if(hasNext()){
            return array[pos++];
        }
        throw new ArrayIndexOutOfBoundsException();
    }
}
