package z1;

import java.util.Iterator;

public class Table<E> implements Iterable<E> {
    private E array[];

    Table(E prevArray[]){
        array=prevArray;
    }

    public Iterator<E> iterator(){
        return new TableIterator<>(array);
    }
}
