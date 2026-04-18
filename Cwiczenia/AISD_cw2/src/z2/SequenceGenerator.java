package z2;

import java.util.Iterator;

public class SequenceGenerator implements Iterator {
    private int b;
    private int e;
    SequenceGenerator(int b, int e){
        this.b=b;
        this.e=e;
    }

    public boolean hasNext(){
        return b <= e;
    }

    public Integer next(){
        if(hasNext()){
            return b++;
        }
        else{
            throw new OutOfBoundsException("Sequence already finished");
        }
    }
}
