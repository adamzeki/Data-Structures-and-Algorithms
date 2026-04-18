package One_Elem;

public class Element<E> {
    private Element next, prev;
    private E value;

    Element(E v){
        value = v;
        next = null;
        prev = null;
    }

    Element(E v, Element nxt){
        value = v;
        next = nxt;
        prev = null;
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
    /*public Element getPrev(){
        return prev;
    }
    public void setPrev(Element p){
        prev = p;
    }*/
}
