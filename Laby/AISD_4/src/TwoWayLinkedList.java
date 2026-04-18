import javax.naming.OperationNotSupportedException;
import java.util.ListIterator;
public class TwoWayLinkedList<E> implements IList<E> {
    private class Element {
        Element prev;
        Element next;
        E value;

        Element(E value){
            this.value = value;
            prev = null;
            next = null;
        }

        /** Wstawienie elementu po this*/
        public void insertAfter(Element elem){
            elem.setPrev(this);
            elem.setNext(this.getNext());
            this.getNext().setPrev(elem);
            this.setNext(elem);
        }

        /**Wstawienie elementu przed this*/
        public void insertBefore(Element elem){
            elem.setNext(this);
            elem.setPrev(this.getPrev());
            this.getPrev().setNext(elem);
            this.setPrev(elem);
        }

        public void remove(){
            this.getPrev().setNext(this.getNext());
            this.getNext().setPrev(this.getPrev());
        }
        public Element getPrev() {
            return prev;
        }

        public void setPrev(Element prev) {
            this.prev = prev;
        }

        public Element getNext() {
            return next;
        }

        public void setNext(Element next) {
            this.next = next;
        }

        public E getValue() {
            return value;
        }

        public void setValue(E value) {
            this.value = value;
        }
    }

    Element sentinel = null;
    Element tailSentinel = null;


    TwoWayLinkedList(){
        sentinel = new Element(null);
        tailSentinel = new Element(null);
        sentinel.setNext(tailSentinel);
        tailSentinel.setPrev(sentinel);
    }

    private Element getElement(int index){
        if(index < 0){
            throw new IndexOutOfBoundsException();
        }
        Element actElem = sentinel.getNext();
        int pos = 0;
        while(actElem != tailSentinel && pos < index){
            pos++;
            actElem = actElem.getNext();
        }
        if(actElem == tailSentinel){
            throw new IndexOutOfBoundsException();
        }
        return actElem;
    }

    private Element getElement(E value){
        Element actElem = sentinel.getNext();
        while(actElem != tailSentinel && !actElem.getValue().equals(value)){
            actElem = actElem.getNext();
        }
        if(actElem == tailSentinel){
            return null;
        }
        return actElem;
    }

    public boolean isEmpty(){
        return sentinel.getNext() == null;
    }

    public void clear(){
        sentinel.setNext(tailSentinel);
        tailSentinel.setPrev(sentinel);
    }

    public boolean contains(E value){
        return getElement(value) != null;
    }

    public E get(int index){
        return (E)getElement(index).getValue();
    }

    public E set(int index, E value){
        Element elem = getElement(index);
        E prevValue = (E)elem.getValue();
        elem.setValue(value);
        return prevValue;
    }

    public int indexOf(E value){
        Element actElem = sentinel.getNext();
        int pos = 0;
        while(actElem != tailSentinel && !actElem.getValue().equals(value)){
            actElem = actElem.getNext();
            pos++;
        }
        if(actElem == tailSentinel){
            return -1;
        }
        return pos;
    }

    public int size(){
        int pos = 0;
        Element actElem = sentinel;
        while(actElem.getNext() != tailSentinel){
            actElem = actElem.getNext();
            pos++;
        }
        return pos;
    }

    public boolean add(E value){
        Element newElem = new Element(value);
        if(tailSentinel.getPrev() == sentinel){
            sentinel.setNext(newElem);
            tailSentinel.setPrev(newElem);
            newElem.setPrev(sentinel);
            newElem.setNext(tailSentinel);
            return true;
        }
        tailSentinel.getPrev().insertAfter(newElem);
        return true;
    }

    public boolean add(int index, E value){
        Element newElem = new Element(value);
        if(index == 0){
            sentinel.insertAfter(newElem);
            return true;
        }
        Element elem = getElement(index - 1);
        elem.insertAfter(newElem);
        return true;
    }

    public E remove(int index){
        Element elem = getElement(index);
        elem.remove();
        return (E)elem.getValue();
    }

    public boolean removeValue(E value){
        Element elem = getElement(value);
        if(elem == null){
            return false;
        }
        elem.remove();
        return true;
    }

    public E front(){
        if(sentinel.getNext() == tailSentinel){
            return null;
        }
        return (E)sentinel.getNext().getValue();
    }

    public E back(){
        if(tailSentinel.getPrev() == sentinel){
            return null;
        }
        return (E)tailSentinel.getPrev().getValue();
    }

    public Element head(){
        return sentinel;
    }

    public Element tail(){
        return tailSentinel;
    }

    public void rotateLeft(int n){
        int listSize = size();
        if(listSize == 0 || n % listSize == 0){
            return;
        }

        n %= listSize;
        Element first = sentinel.getNext();
        Element last = tailSentinel.getPrev();

        for (int i = 0; i < n; i++) {
            Element newFirst = first.getNext();
            Element newLast = first;
            tailSentinel.insertBefore(newLast);
            first = newFirst;
            last = newLast;
        }
        sentinel.setNext(first);
        first.setPrev(sentinel);
        last.setNext(tailSentinel);
        tailSentinel.setPrev(last);
    }

    public ListIterator<E> listIterator() throws OperationNotSupportedException{
        throw new OperationNotSupportedException();
    }
}
