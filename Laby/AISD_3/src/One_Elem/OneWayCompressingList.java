package One_Elem;

import proper_approach.IList;

/*public class OneWayCompressingList<E> implements IList<E> {
    private int C;
    private Element head;
    private Element beforeArr;
    private Element [] arrElement;

    OneWayCompressingList(int C){
        this.C = C;
        head = null;
        arrElement = new Element[C];
    }

    public boolean isEmpty(){
        return head == null && arrElement[0] == null;
    }
    public void clear(){
        head = null;
        for(int i = 0; i < arrElement.length; i++){
            arrElement[i] = null;
        }
    }
    public int size(){
        int s = 0;
        Element actElem = head;
        while(actElem != null){
            s++;
            actElem = actElem.getNext();
        }

        int i = 0;
        while(arrElement[i++] != null){
            s++;
        }
        return s;
    }
    private Element getElement(int index){
        if(index < 0) {
            throw new IndexOutOfBoundsException();
        }
        Element actElem = head;
        while(index > 0 && actElem != null){
            actElem = actElem.getNext();
            index--;
        }
        if(actElem == null) {
            throw new IndexOutOfBoundsException();
        }
        return actElem;
    }
    private Element findLastFree(){
        if(head == null){
            throw new IllegalArgumentException("head cant be null in findLastFree");
        }
        Element actElem = head;
        while(actElem.getNext() != null){
            actElem = actElem.getNext();
        }
        //if(actElem == null){
        //    System.err.println("No elements in list"); POTENTIAL BUG
        //}
        return actElem;
    }
    public boolean add(E e){
        Element<E> newElem = new Element<>(e);
        //List is completely empty
        if(head == null && arrElement[0] == null){
            head = newElem;
            return true;
        }
        //There is no array element
        if(arrElement[0] == null){
            int pos = 0;
            Element actElem = head;
            while(actElem.getNext() != null){
                actElem = actElem.getNext();
                pos++;
            }
            actElem.setNext(newElem);
            pos++;
            //Checking if we need to create an array
            if(pos >= C){
                int p = 0;
                actElem = head;
                while(actElem != null){
                    arrElement[p++] = actElem;
                    actElem = actElem.getNext();
                }
                head = null;
                beforeArr = head;
            }
            return true;
        }
        int x = 0;
        while(arrElement[x] != null){
            x++;
        }
        if(x < arrElement.length){
            arrElement[x] = newElem;
            return true;
        }
        //When there is no space left in the array
        Element pushedElem = arrElement[0];
        if(head == null){
            head = pushedElem;
            head.setNext(null);
        }
        else {
            Element beforeArrayElem = findLastFree();
            beforeArrayElem.setNext(pushedElem);
            pushedElem.setNext(null);
        }

        for(int i = 0; i < arrElement.length - 1; i++){
            arrElement[i] = arrElement[i + 1];
        }
        arrElement[arrElement.length - 1] = newElem;
        return true;
    }
    public void add(int index, E value){
        if(index < 0){
            throw new IndexOutOfBoundsException();
        }
        Element newElem = new Element(value);
        if(index == 0){
            
        }
    }
}*/
