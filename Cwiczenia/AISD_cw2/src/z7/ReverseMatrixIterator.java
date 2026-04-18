package z7;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ReverseMatrixIterator<E> implements Iterator<E> {
    private E matrix[][];
    private int x;
    private int y;

    ReverseMatrixIterator(E aMatrix [][]){
        matrix = aMatrix;
        x = matrix.length - 1;
        y = matrix[x].length - 1;
        //System.out.println(matrix.length);
    }

    public boolean hasNext(){
        return x>=0 && matrix.length>0 && matrix[x].length>0;
    }

    public E next(){
        if(hasNext()){
            if(y == 0){
                if(x>0) {
                    y = matrix[x - 1].length - 1;
                }
                return matrix[x--][0];
            }
            else{
                return matrix[x][y--];
            }
        }
        throw new NoSuchElementException();
    }
}
