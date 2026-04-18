package Array_SingularElem;

import java.lang.reflect.Array;

public class ArrayElement<E> extends Element {
    private E [] arr;
    private SingularElement prev;
    private Element NEXT;
    private int pos;
    private int nextPos;

    ArrayElement(Class<E> clazz, int size, SingularElement prev){
        arr = (E[]) Array.newInstance(clazz, size);
        this.prev = prev;
        NEXT = null;
        pos = 0;
        nextPos = 0;
        for(int i = 0; i < arr.length; i++){
            arr[i] = null;
        }
    }

    public E getValue(int index){
        return arr[index];
    }
    public void setValue(int index, E v){
        arr[index] = v;
    }
    public int arrSize(){
        int i = 0;
        while(arr[i] != null){
            i++;
        }
        return i;
    }
    public Element getNext(){
        return NEXT;
    }
    public void setNext(Element nxt){
        NEXT = nxt;
    }
    public Element getPrev(){
        return prev;
    }
    public void setPrev(SingularElement el){
        prev = el;
    }
    public void add(E e){
        int i = 0;
        while(arr[i] != null){
            i++;
        }
        if(i < arr.length){
            arr[i] = e;
            return;
        }
        SingularElement prevElem = prev;
        SingularElement<E> newElem = new SingularElement<>(this, arr[0]);
        prevElem.setNext(newElem);
        for(int j = 0; j < arr.length - 1; j++){
            arr[j] = arr[j+1];
        }
        arr[arr.length - 1] = e;
    }
}
