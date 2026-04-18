public class Zad6 {
    public static void main(String[] args){
        int [] tab = {76,71, 5, 57,12,50,20,93,20,55,62,3};
        IntegerComparator comp = new IntegerComparator();
        boolean sorted = false;
        int lastl = 0, lastr = 0;

        for(int i = 0; i < tab.length/2; i++){
            sorted = true;
            for(int j = i; j < tab.length - 1 - i; j++){
                if(comp.compare(tab[j], tab[j+1]) > 0){
                    int t = tab[j];
                    tab[j] = tab[j+1];
                    tab[j+1] = t;
                    sorted = false;
                    lastr = j;
                }
            }
            for(int j = tab.length - 1 - i -1; j > i; j--){
                if(comp.compare(tab[j], tab[j-1]) < 0){
                    int t = tab[j];
                    tab[j] = tab[j-1];
                    tab[j-1] = t;
                    sorted = false;
                    lastl = j;
                }
            }
            if(sorted){
                break;
            }

            for(int j = 0; j < tab.length; j++){
                System.out.print(tab[j] + " ");
            }
            System.out.println();
        }
    }
}
