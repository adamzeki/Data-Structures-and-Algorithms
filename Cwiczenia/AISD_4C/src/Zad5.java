public class Zad5 {
    public static void main(String[] args){
        IntegerComparator comp = new IntegerComparator();
        int [] tab = {76,71, 5, 57,12,50,20,93,20,55,62,3};
        for(int i = 0; i < tab.length; i++){
            for(int j = tab.length - 1; j > i; j--){
                if(comp.compare(tab[j-1], tab[j]) > 0){
                    int t = tab[j];
                    tab[j] = tab[j-1];
                    tab[j-1] = t;
                }
            }
            for(int j = 0; j < tab.length; j++){
                System.out.print(tab[j] + " ");
            }
            System.out.println();
        }
    }
}
