public class Zad3 {
    public static void main(String[] args){
        IntegerComparator comp = new IntegerComparator();
        int [] tab = {76,71, 5, 57,12,50,20,93,20,55,62,3};
        for(int i = tab.length - 2; i >= 0; i--){
            int j = i;
            while(comp.compare(tab[j], tab[j+1]) < 0 && j < tab.length - 1){
                int t = tab[j];
                tab[j] = tab[j+1];
                tab[j+1] = t;
                j++;
            }
            for(j = 0; j < tab.length; j++){
                System.out.print(tab[j] + " ");
            }
            System.out.println();
        }
    }
}
