public class Zad4 {
    public static void main(String[] args){
        IntegerComparator comp = new IntegerComparator();
        int [] tab = {76,71, 5, 57,12,50,20,93,20,55,62,3};
        for(int i = tab.length - 1; i >= 0; i--){
            int minIndex = i;
            for(int j = 0; j < i; j++){
                if(comp.compare(tab[j], tab[minIndex]) < 0){
                    minIndex = j;
                }
            }
            if(minIndex != i){
                int t = tab[i];
                tab[i] = tab[minIndex];
                tab[minIndex] = t;
            }
            for(int j = 0; j < tab.length; j++){
                System.out.print(tab[j] + " ");
            }
            System.out.println();
        }
    }
}
