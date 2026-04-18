package testing;

import java.util.*;

public class MergeSortIt {
    private ArrayList<Integer> toSort;
    private Queue<ArrayList<Integer>> q;
    public MergeSortIt(ArrayList<Integer> toSort){
        this.toSort = toSort;
        q = new LinkedList<>();
    }

    public ArrayList<Integer> sort(){
        int size = toSort.size();
        for(int i = 0; i < size; i++){
            q.add(new ArrayList<>(Arrays.asList(toSort.get(i))));
        }
        System.out.println(q);
        while(q.size() != 1){
            ArrayList<Integer> al1 = q.element();
            q.remove();
            ArrayList<Integer> al2 = q.element();
            q.remove();
            if(al1.size() < al2.size()){
                q.add(al1);
                al1 = al2;
                al2 = q.element();
                q.remove();
            }
            q.add(merge(al1, al2));
        }
        return q.element();
    }

    private ArrayList<Integer> merge(ArrayList<Integer> al1, ArrayList<Integer> al2){
        ArrayList<Integer> result = new ArrayList<>();
        Iterator<Integer> it1 = al1.iterator();
        Iterator<Integer> it2 = al2.iterator();
        int a = 0, b = 0;
        boolean has1, has2;
        if(has1 = it1.hasNext()){
            a = it1.next();
        }
        if(has2 = it2.hasNext()){
            b = it2.next();
        }
        while(has1 && has2){
            if(Integer.compare(a, b) <= 0){
                result.add(a);
                if(has1 = it1.hasNext()){
                    a = it1.next();
                }
                else{
                    result.add(b);
                }
            }
            else{
                result.add(b);
                if(has2 = it2.hasNext()){
                    b = it2.next();
                }
                else{
                    result.add(a);
                }
            }
        }
        while(has1 = it1.hasNext()) result.add(it1.next());
        while(has2 = it2.hasNext()) result.add(it2.next());
        return result;
    }
}
