package Array_SingularElem;

public class SingularElement<E> extends Element {
    private E value;
    private Element next;
    SingularElement(Element nxt, E v){
        next = nxt;
        value = v;
    }
    public E getValue(){
        return value;
    }
    public void setValue(E v){
        value = v;
    }
    public Element getNext(){
        return next;
    }
    public void setNext(Element nxt){
        next = nxt;
    }
}
