package z1;

public class Zad1 {
    public static void main(String[] args) {
        Table<Integer> tab1 = new Table<>(new Integer[]{1, 2, 3, 4, 5});
        Table<String> tab2 = new Table<>(new String[]{"AAA"});
        Table<Integer> tab3 = new Table<>(new Integer[]{});
        Table<Integer> tab4 = null;

        for(Integer i : tab1){
            System.out.print(i + " ");
        }
        System.out.println();

        for(String i : tab2){
            System.out.print(i + " ");
        }
        System.out.println();

        for(Integer i : tab3){
            System.out.print(i + " ");
        }
        System.out.println();
    }
}