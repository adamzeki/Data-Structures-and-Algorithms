public class Node<T> implements NodeHost<T>{
    private T key;
    private Node<T> left, right;

    public Node(T key){
        this.key = key;
    }

    public void removeLeft(){
        left = null;
    }

    public void accept(NodeVisitor<T> visitor){
        visitor.visit(this);
    }
    public void removeRight(){
        right = null;
    }

    public void swapKeys(Node<T> node){
        T temp = key;
        this.key = node.getKey();
        node.setKey(temp);
    }

    public T swapKeys(T nKey){
        T temp = key;
        key = nKey;
        return temp;
    }

    public boolean hasLeft(){
        return left != null;
    }

    public boolean hasRight(){
        return right != null;
    }

    public int childCount(){
        if(!hasRight() && !hasLeft()) return 0;
        if(hasRight() && hasLeft()) return 2;
        return 1;
    }

    public void replaceChild(Node<T> toReplace, Node<T> replacement){
        if(toReplace == left){
            left = replacement;
            return;
        }
        right = replacement;
    }

    public T getKey() {
        return key;
    }

    public void setKey(T key) {
        this.key = key;
    }

    public Node<T> getLeft() {
        return left;
    }

    public void setLeft(Node<T> left) {
        this.left = left;
    }

    public Node<T> getRight() {
        return right;
    }

    public void setRight(Node<T> right) {
        this.right = right;
    }
}
