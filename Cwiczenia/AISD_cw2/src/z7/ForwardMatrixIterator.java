package z7;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ForwardMatrixIterator<E> implements Iterator<E> {
    private E matrix[][];
    private int x = 0;
    private int y = 0;

    ForwardMatrixIterator(E aMatrix[][]){
        matrix = aMatrix;
        //System.out.println(matrix[0].length);
    }

    public boolean hasNext(){
        return x < matrix.length && matrix.length!=0 && matrix[x].length!=0;
    }

    public E next(){
        if(hasNext()){
            if(y == matrix[x].length-1){
                int t=y;
                y = 0;
                return matrix[x++][t];
            }
            else{
                return matrix[x][y++];
            }
        }
        throw new NoSuchElementException();
    }
}
