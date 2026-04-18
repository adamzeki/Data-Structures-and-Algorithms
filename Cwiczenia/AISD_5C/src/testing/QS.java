package testing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QS {
    private ArrayList<Integer> toSort;
    Pivot pStrat;
    public QS(ArrayList<Integer> toSort, Pivot pStrat){
        this.toSort = toSort;
        this.pStrat = pStrat;
    }

    public ArrayList<Integer> sort(){
        quickSort(0, toSort.size());
        return toSort;
    }

    private void quickSort(int startIndex, int endIndex){
        if(endIndex - startIndex > 1){
            int partition = partition(startIndex, endIndex);
            quickSort(startIndex, partition);
            quickSort(partition + 1, endIndex);
        }
    }

    private int partition(int nFrom, int nTo){
        int pivot = pStrat.pivot(nFrom, nTo);
        swap(toSort, nFrom, pivot);
        int val = toSort.get(nFrom);
        int idxBigger = nFrom + 1, idxLower = nTo - 1;
        do{
            while(idxBigger <= idxLower && Integer.compare(toSort.get(idxBigger), val) <= 0){
                idxBigger++;
            }
            while(Integer.compare(toSort.get(idxLower), val) > 0){
                idxLower--;
            }
            if(idxBigger < idxLower){
                swap(toSort, idxBigger, idxLower);
            }
        }while(idxBigger < idxLower);
        swap(toSort, idxLower, nFrom);
        return idxLower;
    }

    private void swap(List<Integer> al, int i1, int i2){
        if(i1 != i2){
            int t = al.get(i1);
            al.set(i1, al.get(i2));
            al.set(i2, t);
        }
    }
}
