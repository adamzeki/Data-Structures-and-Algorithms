public class Node<T> {
    public T value;
    public Node<T> left, right;

    public Node(T value){
        this.value = value;
    }

    public boolean hasChildren(){
        return hasLeft() || hasRight();
    }

    public boolean hasLeft(){
        return left != null;
    }

    public boolean hasRight(){
        return right != null;
    }

    public int childCount(){
        if(left == null && right == null){
            return 0;
        }
        if(left != null && right != null){
            return 2;
        }
        return 1;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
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
