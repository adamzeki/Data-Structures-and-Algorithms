package proper_approach;

public class Element<E> {
    private E value;
    private Element next;

    Element(E v){
        value = v;
        next = null;
    }

    public Element getNext(){
        return next;
    }
    public void setNext(Element elem){
        next = elem;
    }
    public E getValue(){
        return value;
    }
    public void setValue(E v){
        value = v;
    }
    public E add(E e){
        return null;
    }
}
