import javax.naming.OperationNotSupportedException;
import java.util.ListIterator;

public interface IList<E> {
    boolean add(E e);
    boolean add(int index, E element);
    void clear();
    boolean contains(E element);
    E get(int index);
    E set(int index, E element);
    int indexOf(E element);
    boolean isEmpty();
    ListIterator<E> listIterator() throws OperationNotSupportedException;
    E remove(int index);
    boolean removeValue(E element);
    int size();
}
