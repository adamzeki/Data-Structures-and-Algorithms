import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        Comparator<Integer> comp = Comparator.naturalOrder();
        NodeVisitor<Integer> visitor = new NodePrinter<>();
        BST<Integer> tree = new BST<>(comp);
        Integer [] tab = {7, 6, 3, 4, 5, 10, 8, 9, 12};
        //Integer[] tab = {3, 2, 4};
        //Integer[] tab = {1, 2, 3, 4, 5};
        for(int i = 0; i < tab.length; i++){
            tree.add(tab[i]);
        }
        tree.inOrderPrint(visitor);
        System.out.println(tree.findSucessor(12));
        System.out.println(tree.findSucessor(7));
        System.out.println(tree.findSucessor(5));
        System.out.println(tree.findSucessor(0));
        System.out.println(tree.min());
        System.out.println(tree.max());
        tree.delete(10);
        tree.delete(7);
        tree.inOrderPrint(visitor);
        /*System.out.println(tree.findSucessor(2));
        System.out.println(tree.findSucessor(3));
        System.out.println(tree.findSucessor(4));
        tree.delete(4);
        System.out.println(tree.findSucessor(2));
        System.out.println(tree.findSucessor(3));
        System.out.println(tree.findSucessor(4));*/

        /*tree.inOrderPrint(visitor);
        for(int i = 0; i <= 5; i++){
            System.out.println(tree.findSucessor(i));
        }*/
        BST<Integer> subTree = tree.mostUnbalancedSubtree();
        subTree.inOrderPrint(visitor);
    }
}