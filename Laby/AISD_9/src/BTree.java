import java.util.Comparator;
import java.util.Queue;
import java.util.LinkedList;
public class BTree<T> {
    private int t;
    private Comparator<T> comparator;
    private Class<T> clazz;
    private BNode<T> root;
    public BTree(int t, Comparator<T> comparator, Class<T> clazz){
        this.t = t;
        this.comparator = comparator;
        this.clazz = clazz;
    }

    public T find(T value){
        if(root == null){
            return null;
        }
        BNode<T> node = privFind(root, value);
        if(node == null) return null;
        return value;
    }

    private BNode<T> privFind(BNode<T> node, T value){
        int b=0, e=node.getN()-1, m=0;
        while(b <= e){
            m = (b+e)/2;
            if(comparator.compare(node.getKeys()[m], value) < 0){
                b = m+1;
            }
            else if(comparator.compare(node.getKeys()[m],value) == 0){
                return node;
            }
            else{
                e = m-1;
            }
        }
        int i = b;
        if(node.isLeaf()){
            return null;
        }
        return privFind(node.getChildren()[i], value);
    }

    public boolean insert(T value){
        if(root == null){
            root = new BNode<>(t, false, comparator, clazz);
            root.getKeys()[0] = value;
            root.setN(1);
            return true;
        }
        if(root.getChildren()[0] == null){
            boolean baba = root.noChildRootInsert(value, this);
            if(!baba){
                System.out.println("Value was already in tree");
                return false;
            }
            return true;
        }
        boolean baba = root.nodeInsert(null, 0, value, this);
        if(!baba){
            System.out.println("Value was already in tree");
            return false;
        }
        return true;
    }

    public void delete(T value){
        if(root == null){
            return;
        }
        root.nodeDelete(null, 0, value, this);
    }

    public void inOrderPrint(){
        if(root != null) {
            root.nodeInOrderPrint();
        }
    }

    public void levelPrint(){
        Queue<BNode<T>> queue = new LinkedList<>();
        if(root != null){
            queue.add(root); queue.add(null);
            while(!queue.isEmpty()){
                BNode<T> node = queue.remove();
                if(node == null){
                    System.out.println();
                    if(queue.peek() != null) {
                        queue.add(null);
                    }
                }
                else {
                    if (!node.isLeaf()) {
                        for (int i = 0; i <= node.getN(); i++) {
                            queue.add(node.getChildren()[i]);
                        }
                    }
                    node.printKeys();
                }
            }
        }
    }

    public void printRoot(){
        for(int i = 0; i < root.getN(); i++){
            System.out.print(root.getKeys()[i] + " ");
        }
    }

    public BNode<T> getRoot() {
        return root;
    }

    public void setRoot(BNode<T> root) {
        this.root = root;
    }
}
