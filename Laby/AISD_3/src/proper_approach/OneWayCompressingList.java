package proper_approach;

import java.util.ArrayList;
import java.util.ListIterator;

public class OneWayCompressingList<E> implements IList<E>{
    private Element head = null;
    private int C;

    OneWayCompressingList(int C){
        if(C < 1){
            throw new IllegalArgumentException("Compress size cant be less than 1");
        }
        this.C = C;
    }
    private Element findPrev(Element elem){
        if(elem == null){
            throw new IllegalArgumentException();
        }
        if(head == null){
            throw new IndexOutOfBoundsException("Can't find previous element to something that doesn't exist");
        }
        Element actElem = head;

        while(actElem != null && actElem.getNext() != elem){
            actElem = actElem.getNext();
        }
        if(actElem == null){
            throw new IndexOutOfBoundsException();
        }
        return actElem;
    }
    private Element getElement(int index){
        if(index < 0){
            throw new IllegalArgumentException("Input index < 0 in getElement");
        }
        Element actElem = head;
        while(index > 0 && actElem != null){
            if(actElem instanceof ArrayElement<?>){
                if(index < ((ArrayElement<?>)actElem).elementsCount()){
                    return ((ArrayElement<?>)actElem).getElement(index);
                }
                index = index - ((ArrayElement<?>)actElem).elementsCount();
            }
            else{
                index--;
            }
            actElem = actElem.getNext();
        }
        if(actElem instanceof ArrayElement<?> && index == 0){
            return ((ArrayElement<?>)actElem).getElement(0);
        }
        if(actElem == null){
            return null;
        }
        return actElem;
    }

    public int palindromeBreakIndex(int a, int b){
        if(head == null || head.getNext() == null){
            return -1;
        }

        int pos = 0;
        throw new UnsupportedOperationException();
    }

    public boolean isEmpty(){
        return head == null;
    }
    public void clear(){
        head = null;
    }
    public int size(){
        int pos = 0;
        Element actElem = head;
        while(actElem != null){
            if(actElem instanceof ArrayElement<?>){
                pos += ((ArrayElement<?>)actElem).elementsCount();
            }
            else{
                pos++;
            }
            actElem = actElem.getNext();
        }
        return pos;
    }
    private int singleCount(){
        int pos = 0;
        Element actElem = head;
        while(actElem != null && !(actElem instanceof ArrayElement<?>)){
            pos++;
            actElem = actElem.getNext();
        }
        return pos;
    }
    private void compress(){
            ArrayElement<E> newArrElem = new ArrayElement<>(C);
            Element actElem2 = head;

            while(actElem2 != null && !(actElem2 instanceof ArrayElement<?>)){
                if(newArrElem.addElem(actElem2) != null){
                    throw new IndexOutOfBoundsException("Too many singular elements to create arrayelement");
                }
                actElem2 = actElem2.getNext();
            }

            head = newArrElem;
            if(actElem2 != null){
                ((ArrayElement<?>) actElem2).setPrev(head);
                head.setNext(actElem2);
            }
    }
    public boolean add(E value){
        //If list is completely epmty
        if(head == null){

            if(C == 1){
                head = new ArrayElement<E>(C);
                head.setValue(value);
            }
            else{
                head = new Element(value);
            }
            return true;
        }

        Element actElem = head;
        Element newElem = new Element(value);

        //Finding last element of the list
        while(actElem.getNext() != null){
            actElem = actElem.getNext();
        }

        //When it's an arrayelement
        if(actElem instanceof ArrayElement<?>){

            while(actElem instanceof ArrayElement<?> && newElem != null){

                newElem = ((ArrayElement<?>) actElem).addElem(newElem);
                actElem = ((ArrayElement<?>) actElem).getPrev();
            }

            //This means that we didn't have to eject any objects from arrayelement
            if(newElem == null){
                return true;
            }
            //This means that there were no singular elements in the list
            //You could say that actElem is at index -1, so actElem.getNext() would be index 0, the head
            //So we want to insert newElem in place of the head, shifting the list accordingly
            //Can't return true, since C could be equal to one, meaning we'd still have to compress
            if(actElem == null){
                newElem.setNext(head);
                ((ArrayElement<E>)head).setPrev(newElem);
                head = newElem;
            }
            else {
                newElem.setNext(actElem.getNext());
                ((ArrayElement<?>) actElem.getNext()).setPrev(newElem);
                actElem.setNext(newElem);
            }
        }

        //When it's not an arrayelement (meaning there are no arrays yet)
        else{
            actElem.setNext(newElem);
        }

        //Checking if we need to create an array
        if(singleCount() >= C){
            compress();
        }
        return true;
    }
    public boolean add(int index, E value){
        if(index < 0){
            throw new IndexOutOfBoundsException();
        }
        if(head == null){
            throw new IndexOutOfBoundsException();
        }

        Element newElem = new Element(value);
        if(index == 0){
            newElem.setNext(head);
            head = newElem;
        }
        else{
            Element actElem = head;
            Element behindIndexElem = null;
            while(index > 0 && actElem != null){
                if(index == 1){
                    behindIndexElem = actElem;
                }

                if(actElem instanceof ArrayElement<?>){
                    if(index < ((ArrayElement<?>)actElem).elementsCount()){
                        break;
                    }
                    index -= ((ArrayElement<?>)actElem).elementsCount();
                }
                else{
                    index--;
                }
                actElem = actElem.getNext();
            }
            if(actElem == null){
                throw new IndexOutOfBoundsException();
            }

            if(actElem instanceof ArrayElement<?>){
                newElem = ((ArrayElement<?>)actElem).insertElem(newElem, index);
                actElem = ((ArrayElement<?>) actElem).getPrev();

                while(actElem instanceof ArrayElement<?>){
                    newElem = ((ArrayElement<?>) actElem).insertElem(newElem, C-1);
                    actElem = ((ArrayElement<?>) actElem).getPrev();
                }
                if(actElem == null){
                    newElem.setNext(head);
                    ((ArrayElement<?>)head).setPrev(newElem);
                    head = newElem;
                }
                else {
                    newElem.setNext(actElem.getNext());
                    ((ArrayElement<?>) actElem.getNext()).setPrev(newElem);
                    actElem.setNext(newElem);
                }
            }
            else{
                newElem.setNext(behindIndexElem.getNext());
                behindIndexElem.setNext(newElem);
            }
        }
        if(singleCount() >= C){
            compress();
        }
        return true;
    }
    public boolean contains(E value){
        return indexOf(value) >= 0;
    }
    public E get(int index){
        Element elem = getElement(index);
        return (E) elem.getValue();
    }
    public E set(int index, E value){
        Element changedElem = getElement(index);
        E oldValue = (E)changedElem.getValue();
        changedElem.setValue(value);
        return oldValue;
    }
    public int indexOf(E value){
        int pos = 0;
        Element actElem = head;
        while(actElem != null){
            if(actElem instanceof ArrayElement<?>){
                for(int i = 0; i < ((ArrayElement<?>)actElem).elementsCount(); i++){
                    if(((ArrayElement<?>)actElem).getValue(i) == value){
                        return pos;
                    }
                    pos++;
                }
            }
            else{
                if(actElem.getValue() == value){
                    return pos;
                }
                pos++;
            }
            actElem = actElem.getNext();
        }
        return -1;
    }
    public ListIterator<E> listIterator(){
        return null;
    }
    public E remove(int index){
        if(index < 0 || index > size()){
            throw new IndexOutOfBoundsException();
        }

        if(head == null){
            throw new IllegalArgumentException();
        }

        if(index == 0 ){
            if(!(head instanceof ArrayElement<?>)) {
                E retValue = (E) head.getValue();
                head = head.getNext();
                return retValue;
            }
            ((ArrayElement<?>)head).removeElement(0);
            ((ArrayElement<?>) head).shiftToLeft();
        }

        Element actElem = head;
        Element behindIndexElem = null;
        while(index > 0 && actElem != null){
            if(index == 1){
                behindIndexElem = actElem;
            }

            if(actElem instanceof ArrayElement<?>){
                if(index < ((ArrayElement<?>)actElem).elementsCount()){
                    break;
                }
                index -= ((ArrayElement<?>)actElem).elementsCount();
            }
            else{
                index--;
            }
            actElem = actElem.getNext();
        }
        if(actElem == null){
            throw new IndexOutOfBoundsException();
        }
        E retValue = (E) ((ArrayElement<?>) actElem).getValue(index);

        if(actElem instanceof ArrayElement<?>){

            ((ArrayElement<?>) actElem).removeElement(index);

            while(((ArrayElement<?>) actElem).getPrev() instanceof ArrayElement<?>){

                ArrayElement<E> prev = (ArrayElement<E>) ((ArrayElement<?>) actElem).getPrev();
                if(prev.getElement(C - 1) == null){
                    ((ArrayElement<?>) actElem).setElement(prev.removeElement(prev.getLastNotNullIndexR()), 0);
                }
                else {
                    ((ArrayElement<?>) actElem).setElement(prev.removeElement(C - 1), 0);
                }
            }
            //can't return because we might need to decompress
            if(singleCount() == 0){
                ((ArrayElement<?>) actElem).shiftToLeft();
            }
            else{
                while(((ArrayElement<?>) actElem).hasSpace() > 0 && singleCount() > 0){

                    Element prevSingle = findPrev(actElem);
                    ((ArrayElement<?>) actElem).shiftToRight();
                    ((ArrayElement<?>) actElem).setElement(prevSingle, 0);
                    findPrev(prevSingle).setNext(actElem);
                }
            }
        }
        else{
            if(findPrev(actElem) == null){
                head = actElem.getNext();
            }
            else {
                findPrev(actElem).setNext(actElem.getNext());
            }
        }

        Element actElem2 = head;
        while(!(actElem2 instanceof ArrayElement<?>)){
            actElem2 = actElem2.getNext();
        }

        if(((ArrayElement<?>) actElem2).elementsCount() < C/2){
            decompress(actElem2);
        }
        return retValue;
    }

    private void decompress(Element elem){
        while(((ArrayElement<?>) elem).elementsCount() > 0){
            Element newElem = ((ArrayElement<?>) elem).getElement(0);
            if(findPrev(elem) == null){
                head = newElem;
            }
            else{
                findPrev(elem).setNext(newElem);
            }
            newElem.setNext(elem);
            ((ArrayElement<?>) elem).shiftToLeft();
        }
        findPrev(elem).setNext(elem.getNext());
    }

    public boolean remove(E value){
        int index = indexOf(value);
        if(index >= 0 ){
            remove(index);
            return true;
        }
        return false;
    }
}
