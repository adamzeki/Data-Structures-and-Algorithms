import java.util.Comparator;
import java.util.LinkedList;
import java.util.Queue;
public class MaxHeap<T> implements BinaryHeap<T> {
    public Node<T> root;
    public int size = 0;
    Comparator<T> comparator;
    Queue<Node<T>> q = new LinkedList<>();

    public MaxHeap(Comparator<T> comparator){
        root = null;
        this.comparator = comparator;
    }

    public void add(T element){
        if(element == null){
            System.out.println("Niepoprawna wartość w add");
            return;
        }
        size++;
        if(root == null){
            root = new Node<>(element);
            return;
        }
        //print(root);
        Node<T> currentNode = root;
        int t = size;
        String bits = bitRep(t);
        //System.out.println("bits " + t + " " + bits);

        for(int i = 0; i < bits.length(); i++){

            if(comparator.compare(currentNode.getValue(), element) < 0){
                T temp = currentNode.getValue();
                currentNode.setValue(element);
                element = temp;
            }

            if(i < bits.length() - 1) {
                if (bits.charAt(i) == '0') {
                    currentNode = currentNode.getLeft();
                } else {
                    currentNode = currentNode.getRight();
                }
            }

        }
        //System.out.println(element);
        if(currentNode.getLeft() == null){
            currentNode.setLeft(new Node<>(element));
            return;
        }
        if(currentNode.getRight() == null){
            currentNode.setRight(new Node<>(element));
            return;
        }
    }

    public T maximum(){
        if(root == null){
            return null;
        }
        String bitRep = bitRep(size);
        T retValue = root.getValue();
        Node<T> currentNode = root;
        Node<T> prevNode = null;

        for(int i = 0; i < bitRep.length(); i++){
            if(bitRep.charAt(i) == '0'){
                prevNode = currentNode;
                currentNode = currentNode.getLeft();
            }
            else{
                prevNode = currentNode;
                currentNode = currentNode.getRight();
            }
        }

        if(currentNode == root){
            clear();
            return retValue;
        }

        root.setValue(currentNode.getValue());
        if(prevNode.hasRight()){
            prevNode.setRight(null);
        }
        else{
            prevNode.setLeft(null);
        }
        fix(root);
        size--;
        return retValue;
    }


    private void fix(Node<T> node){
        if(node.childCount() == 2) {
            if (comparator.compare(node.getValue(), node.getLeft().getValue()) < 0 || comparator.compare(node.getValue(), node.getRight().getValue()) < 0) {
                if (comparator.compare(node.getLeft().getValue(), node.getRight().getValue()) < 0) {
                    swapValues(node, node.getRight());
                    fix(node.getRight());
                } else {
                    swapValues(node, node.getLeft());
                    fix(node.getLeft());
                }
            }
        }
        else if(node.hasLeft()){
            if(comparator.compare(node.getValue(), node.getLeft().getValue()) < 0){
                swapValues(node, node.getLeft());
                fix(node.getLeft());
            }
        }
        /*else if(node.hasRight()){
            if(comparator.compare(node.getValue(), node.getRight().getValue()) < 0){
                swapValues(node, node.getRight());
                fix(node.getRight());
            }
        }*/
    }

    public void print(Node<T> node){
        if(node.hasLeft()){
            print(node.getLeft());
        }
        System.out.print(node.getValue() + " ");
        if(node.hasRight()){
            print(node.getRight());
        }
    }

    private void swapValues(Node<T> n1, Node<T> n2){
        T temp = n1.getValue();
        n1.setValue(n2.getValue());
        n2.setValue(temp);
    }

    private String bitRep(int n){
        StringBuilder s = new StringBuilder();
        StringBuilder result = new StringBuilder();
        while(n > 0) {
            s.append(n % 2);
            n /= 2;
        }
        for(int i = s.length() - 2; i >= 0; i--){
            result.append(s.charAt(i));
        }
        return result.toString();
    }

    public void clear(){
        root = null;
        size = 0;
    }

    public void widePrint(){
        q.clear();
        if(root == null){
            System.out.println("Heap doesnt exist");
            return;
        }
        q.add(root);
        while(!q.isEmpty()){
            Node<T> currNode = q.peek();
            if(currNode.hasLeft()){
                q.add(currNode.getLeft());
                if(currNode.hasRight()){
                    q.add(currNode.getRight());
                }
            }
            System.out.print(q.remove().getValue() + " ");
        }

    }
}
