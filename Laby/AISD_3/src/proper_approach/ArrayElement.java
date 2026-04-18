package proper_approach;

import java.lang.reflect.Array;

public class ArrayElement<E> extends Element<E> {
    private Element [] array;
    private Element prev;
    ArrayElement(int size){
        super(null);
        array = new Element[size];
        prev = null;
    }

    public Element getElement(int index){
        if(index >= array.length || index < 0){
            throw new IndexOutOfBoundsException(index + " out of bounds");
        }
        return array[index];
    }

    public E getValue(int index){
        if(index >= array.length || index < 0){
            throw new IndexOutOfBoundsException(index + " out of bounds");
        }

        return (E) array[index].getValue();
    }

    public void setValue(E e, int index){
        if(index >= array.length || index < 0){
            throw new IndexOutOfBoundsException(index + " out of bounds");
        }
        array[index] = new Element(e);
    }

    public void setElement(Element elem, int index){
        if(index >= array.length || index < 0){
            throw new IndexOutOfBoundsException(index + " out of bounds");
        }
        array[index] = elem;
    }

    public void setPrev(Element elem){
        prev = elem;
    }
    public Element getPrev(){
        return prev;
    }

    public Element addElem(Element newElem){
        int pos = 0;
        while(pos < array.length && array[pos] != null){
            pos++;
        }
        if(pos < array.length){
            array[pos] = newElem;
            return null;
        }
        Element ejectedElem = array[0];
        for(int i = 0; i < array.length - 1; i++){
            array[i] = array[i + 1];
        }
        array[array.length - 1] = newElem;
        return ejectedElem;
    }

    public Element insertElem(Element newElem, int index){
        if(index < 0 || index > array.length){
            throw new IndexOutOfBoundsException();
        }
        //We move all indexes before index (index EXCLUDED) one space back, so index relatively increases by one
        if(index == 0){
            return newElem;
        }

        Element ejectedElem = array[0];
        for(int i = 0; i < index - 1; i++){
            array[i] = array[i + 1];
        }
        array[index - 1] = newElem;
        return ejectedElem;
    }

    public int elementsCount(){
        int count = 0;
        for(int i = 0; i < array.length; i++){
            if(array[i] != null){
                count++;
            }
        }
        return count;
    }

    public Element removeElement(int index){
        if(index < 0 || index > array.length){
            throw new IndexOutOfBoundsException();
        }

        Element retElem = array[index];
        array[index] = null;
        for(int i = index; i > 0; i--){
            array[i] = array[i - 1];
        }
        array[0] = null;
        return retElem;
    }

    public void shiftToLeft(){
        for(int i = 0; i < array.length - 1; i++){
            array[i] = array[i + 1];
        }
        array[array.length - 1] = null;
    }

    public void shiftToRight(){
        for(int i = array.length - 1; i > 0; i--){
            array[i] = array[i - 1];
        }
        array[0] = null;
    }

    public int getLastNotNullIndexR(){
        int index = 0;
        while(index < array.length && array[index] != null){
            index++;
        }
        if(index == array.length - 1){
            return index;
        }
        return --index;
    }

    public int hasSpace(){
        int sum = 0;
        for(int i = 0; i < array.length; i++){
            if(array[i] == null){
                sum++;
            }
        }
        return sum;
    }
}
