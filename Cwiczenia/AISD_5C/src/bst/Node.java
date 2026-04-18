package bst;

public class Node {
    private int key;
    Node parent, left, right;

    public Node(Node parent, int key){
        this.parent = parent;
        this.key = key;
        left = null;
        right = null;
    }

    public boolean hasLeft() {
        return left != null;
    }

    public boolean hasRight(){
        return right != null;
    }

    public int getKey() {
        return key;
    }

    public void setKey(int key) {
        this.key = key;
    }

    public Node getParent() {
        return parent;
    }

    public void setParent(Node parent) {
        this.parent = parent;
    }

    public Node getLeft() {
        return left;
    }

    public void setLeft(Node left) {
        this.left = left;
    }

    public Node getRight() {
        return right;
    }

    public void setRight(Node right) {
        this.right = right;
    }

    public int childCount(){
        int cnt = 0;
        if(left != null) cnt++;
        if(right != null) cnt++;
        return cnt;
    }

    public void removeChild(Node node){
        if(right == node){
            right = null;
            return;
        }
        if(left == node){
            left = null;
            return;
        }
        System.out.println("Parent " + parent.getKey() + " doesnt have child " + node.getKey());
    }

    @Override
    public String toString() {
        return "Node{" + "key=" + key + ", parent=" + (parent!=null ? parent.getKey() : "no parent") + ", left=" + (left!=null ? left.getKey() : "no left") + ", right=" + (right!=null ? right.getKey() : "no right") + '}';
    }
}
