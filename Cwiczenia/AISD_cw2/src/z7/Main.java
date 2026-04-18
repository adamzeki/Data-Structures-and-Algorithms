package z7;

import java.util.Iterator;

public class Main {
    public static void main(String []args){
        Iterator<Integer> it1 = new ForwardMatrixIterator<Integer>(new Integer[][]{{1, 2, 3}, {4}, {5, 6}});
        Iterator<Integer> it2 = new ReverseMatrixIterator<Integer>(new Integer[][]{{1, 2, 3}, {4}, {5, 6}});
        Iterator<Integer> it3 = new ForwardMatrixIterator<Integer>(new Integer[][]{{1}});
        Iterator<Integer> it4 = new ReverseMatrixIterator<Integer>(new Integer[][]{{1}});
        Iterator<Integer> it5 = new ForwardMatrixIterator<Integer>(new Integer[][]{{}});
        Iterator<Integer> it6 = new ReverseMatrixIterator<Integer>(new Integer[][]{{}});

        while(it1.hasNext()){
            System.out.print(it1.next() + " ");
        }
        System.out.println();
        while(it2.hasNext()){
            System.out.print(it2.next() + " ");
        }
        System.out.println();
        while(it3.hasNext()){
            System.out.print(it3.next() + " ");
        }
        System.out.println();
        while(it4.hasNext()){
            System.out.print(it4.next() + " ");
        }
        System.out.println();
        while(it5.hasNext()){
            System.out.print(it5.next() + " ");
        }
        System.out.println();
        while(it6.hasNext()){
            System.out.print(it6.next() + " ");
        }
    }
}
