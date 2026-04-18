import java.util.Comparator;
import java.util.Queue;
import java.util.LinkedList;
public class BST<T> {
    private Node<T> root;
    private Comparator<T> comparator;
    //private int maxdiff;
    //private Node<T> maxDiffRoot;

    public BST(Comparator<T> comparator){
        this.comparator = comparator;
    }

    public void add(T elem){
        if(root == null){
            root = new Node<>(elem);
            return;
        }
        Node<T> prevNode = null;
        Node<T> currentNode = root;
        while(currentNode != null){
            prevNode = currentNode;
            if(comparator.compare(elem, currentNode.getKey()) <= 0){
                currentNode = currentNode.getLeft();
            }
            else{
                currentNode = currentNode.getRight();
            }
        }

        if (comparator.compare(elem, prevNode.getKey()) <= 0) {
            prevNode.setLeft(new Node<>(elem));
        } else {
            prevNode.setRight(new Node<>(elem));
        }
    }

    public T find(T elem){
        Node<T> node = search(elem, root);
        return node==null ? null : node.getKey();
    }

    private Node<T> search(T elem, Node<T> node) {
        if(node == null){
            return null;
        }
        if(comparator.compare(elem, node.getKey()) < 0){
            return search(elem, node.getLeft());
        }
        else if(comparator.compare(elem, node.getKey()) > 0){
            return search(elem, node.getRight());
        }
        else{
            return node;
        }
    }

    public T min(){
        if(root == null){
            return null;
        }
        return findMin(root);
    }

    private T findMin(Node<T> node){
        if(node.hasLeft()){
            return findMin(node.getLeft());
        }
        return node.getKey();
    }

    private Node<T> findMinNode(Node<T> node){
        if(node.hasLeft()){
            return findMinNode(node.getLeft());
        }
        return node;
    }

    public T max(){
        if(root == null){
            return null;
        }
        return findMax(root);
    }

    private T findMax(Node<T> node){
        if(node.hasRight()){
            return findMax(node.getRight());
        }
        return node.getKey();
    }

    public T findSucessor(T elem){
        Node<T> node = search(elem, root);
        if(node == null){
            System.out.println("Value " + elem + " isnt in the tree");
            return null;
        }

        if(node.hasRight()){
            return findMin(node.getRight());
        }

        if(!root.hasLeft()){
            return null;
        }
        String path = createPath(elem);
        T retValue = null;
        Node<T> prevNode = null;
        Node<T> currentNode = root;
        boolean has1 = false;

        for(int i = 0; i < path.length(); i++){
            if(path.charAt(i) == '0'){
                prevNode = currentNode;
                currentNode = currentNode.getLeft();
            }
            else{
                if(i > 0 && path.charAt(i-1) == '0'){
                    retValue = prevNode.getKey();
                }
                has1 = true;
                prevNode = currentNode;
                currentNode = currentNode.getRight();
            }
        }
        if(!has1 && path.length()>0){
            retValue = prevNode.getKey();
        }
        return retValue;
    }

    private String createPath(T elem){
        if(root == null){
            return null;
        }
        Node<T> currentNode = root;
        StringBuilder path = new StringBuilder();
        while(currentNode != null && comparator.compare(elem, currentNode.getKey()) != 0){
            if(comparator.compare(elem, currentNode.getKey()) < 0){
                path.append("0");
                currentNode = currentNode.getLeft();
            }
            else{
                path.append("1");
                currentNode = currentNode.getRight();
            }
        }
        if(currentNode == null){
            return null;
        }
        return path.toString();
    }

    public void getRoot(){
        System.out.println("Root: " + root.getKey());
    }

    public T delete(T elem){
        if(root == null){
            return null;
        }
        Node<T> removeNode = root;
        Node<T> removeParent = null;
        while(removeNode != null && comparator.compare(elem, removeNode.getKey()) != 0){
            if(comparator.compare(elem, removeNode.getKey()) < 0){
                removeParent = removeNode;
                removeNode = removeNode.getLeft();
            }
            else{
                removeParent = removeNode;
                removeNode = removeNode.getRight();
            }
        }
        if(removeNode == null){
            System.out.println("Cant remove element " + elem + " since its not in the tree");
            return null;
        }
        if(removeNode.childCount() == 0){
            if(removeParent != null) {
                removeParent.replaceChild(removeNode, null);
            }
            else{
                root = null;
            }
            return removeNode.getKey();
        }
        if(removeNode.childCount() == 1){
            if(removeNode.hasLeft()){
                if(removeParent != null) {
                    removeParent.replaceChild(removeNode, removeNode.getLeft());
                }
                else{
                    root = removeNode.getLeft();
                }
                return removeNode.getKey();
            }
            if(removeParent != null) {
                removeParent.replaceChild(removeNode, removeNode.getRight());
            }
            else{
                root = removeNode.getRight();
            }
            return removeNode.getKey();
        }
        Node<T> successor = findMinNode(removeNode.getRight());
        delete(successor.getKey());
        removeNode.swapKeys(successor);
        return successor.getKey();
    }

    public void inOrderPrint(NodeVisitor<T> visitor){
        pvInOrder(root, visitor);
        System.out.println();
    }

    private void pvInOrder(Node<T> node, NodeVisitor<T> visitor){
        if(node == null){
            return;
        }
        pvInOrder(node.getLeft(), visitor);
        node.accept(visitor);
        pvInOrder(node.getRight(), visitor);
    }

    public BST<T> mostUnbalancedSubtree(){
        if(root == null){
            return null;
        }
        NodeDiffPair<T> pair = new NodeDiffPair<>(root, -1);
        heightCounter(root, pair);
        return createSubTree(pair.node);
    }

    private int heightCounter(Node<T> node, NodeDiffPair<T> pair){
        if(node == null){
            return 0;
        }
        int leftH = heightCounter(node.getLeft(), pair) + 1;
        int rightH = heightCounter(node.getRight(), pair) + 1;
        if(Math.abs(leftH - rightH) >= pair.diff){
            pair.setdiff(Math.abs(leftH - rightH));
            pair.setNode(node);
        }
        return Math.max(leftH, rightH);
    }

    private BST<T> createSubTree(Node<T> node){
        Queue<Node<T>> q = new LinkedList<>();
        BST<T> newTree = new BST<>(this.comparator);

        q.add(node);
        while(!q.isEmpty()){
            Node<T> currentNode = q.remove();
            if(currentNode.hasLeft()){
                q.add(currentNode.getLeft());
            }
            if(currentNode.hasRight()){
                q.add(currentNode.getRight());
            }
            newTree.add(currentNode.getKey());
        }
        return newTree;
    }
}
