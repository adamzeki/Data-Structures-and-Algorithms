package z4;

import java.util.Iterator;

public class MainIterator<E> implements Iterator<E> {
    private Iterator<E> it1, it2;
    private int k=0;
    MainIterator(Iterator<E> iter1, Iterator<E> iter2){
        it1=iter1;
        it2=iter2;
    }

    public boolean hasNext(){
        return (it1.hasNext() || it2.hasNext());
    }

    public E next(){
        if(hasNext()){
            if(k%2==0){
                k++;
                if(it1.hasNext()){
                    return it1.next();
                }
                return it2.next();
            }
            else{
                k++;
                if(it2.hasNext()){
                    return it2.next();
                }
                return it1.next();
            }
        }
        else{
            throw new OutOfBoundsException("Both iterators are finished");
        }
    }
}
