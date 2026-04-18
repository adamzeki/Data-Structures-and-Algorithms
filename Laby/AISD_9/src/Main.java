import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        Comparator<Integer> comparator = Comparator.naturalOrder();
        BTree<Integer> tree = new BTree<>(3, comparator, Integer.class);
        int test = 2;
        switch(test){
            case 1:
                for (int i = 0; i < 10; i++) {
                    tree.insert(i);
                }
                tree.levelPrint();
                tree.delete(4);
                tree.delete(5);
                tree.levelPrint();
                tree.delete(6);
                tree.levelPrint();
                tree.insert(10);
                tree.delete(3);
                tree.delete(2);
                tree.delete(1);
                tree.levelPrint();
                tree.delete(0);
                tree.levelPrint();
                break;
            case 2:
                for(int i = 25; i >= 0; i--){
                    tree.insert(i);
                }
                System.out.println(tree.find(30));
                System.out.println(tree.find(5));
                tree.insert(5);
                tree.levelPrint();
                tree.delete(20);
                tree.levelPrint();
                System.out.println();
                tree.delete(23);
                tree.levelPrint();
                System.out.println();
                tree.delete(5);
                tree.levelPrint();
                System.out.println();
                tree.delete(4);
                tree.delete(3);
                tree.delete(2);
                tree.levelPrint();
                System.out.println();
                tree.delete(8);
                tree.delete(7);
                tree.delete(6);
                tree.levelPrint();
                System.out.println();
                tree.delete(12);
                tree.levelPrint();
                break;
        }
    }
}