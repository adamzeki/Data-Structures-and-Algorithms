package Array_SingularElem;

/*public class OneWayCompressingList<E> implements IList<E> {
    private Element e;
    private int C;
    private boolean arrElemExists;
    private SingularElement<E> head = null;

    public OneWayCompressingList(int C) {
        this.C = C;
        arrElemExists = false;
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
        while(actElem != null && !(actElem instanceof ArrayElement)){
            pos++;
            actElem = actElem.getNext();
        }
        if(actElem instanceof ArrayElement){
            pos += ((ArrayElement<?>) actElem).arrSize();
        }
        return pos;
    }

    public boolean add(E e, Class<E> clazz){
        //Array_SingularElem.ArrayElement already exists
        if(arrElemExists){
            Element actElem = head;
            while(!(actElem instanceof ArrayElement)){
                actElem = actElem.getNext();
            }
            ((ArrayElement<E>) actElem).add(e);
            return true;
        }
        SingularElement<E> newElem = new SingularElement<>(null, e);
        //Array_SingularElem.ArrayElement doesnt exist (yet)
        if(head == null){
            head = newElem;
        }
        else{
            Element actElem = head;
            while(actElem.getNext() != null){
                actElem = actElem.getNext();
            }
            actElem.setNext(newElem);
        }
        //Checking whether arrayelement should be created
        if(size() >= C){
            arrElemExists = true;
            ArrayElement<E> newArrElem = new ArrayElement<>(clazz, C, head);
            SingularElement<E> actElem = head;
            //odtad na pewno zle, przypiszesz wartosc head, a takowa nie istnieje
            while(actElem.getNext() != null){
                newArrElem.add(actElem.getValue());
                actElem = (SingularElement<E>) actElem.getNext();
            }

        }
    }
}*/
