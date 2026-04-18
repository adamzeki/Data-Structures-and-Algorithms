package bst;

public class Z8 {
    public static void main(String []args){
        BST tree = new BST();
        tree.insert(20); tree.insert(7); tree.insert(10);
        tree.insert(25); tree.insert(4); tree.insert(1);
        tree.insert(2); tree.insert(12); tree.insert(30);
        tree.delete(12); tree.delete(1);
        tree.delete(20);

        System.out.println(tree.nodeCount(tree.getRoot()));
        System.out.println(tree.treeHeight(tree.getRoot(), 0));
        System.out.println(tree.evenNodes(tree.getRoot()));
        System.out.println(tree.singleChildNodes(tree.getRoot()));
        System.out.println(tree.oneBrotherNodes(tree.getRoot()));
        tree.preOrderPrint(tree.getRoot());
        System.out.println();
        tree.inOrderPrint(tree.getRoot());
        System.out.println();
        tree.postOrderPrint(tree.getRoot());
    }
}
