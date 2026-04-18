public class NodeDiffPair<T> {
    public Node<T> node;
    public int diff;
    public NodeDiffPair(Node<T> node, int diff){
        this.node = node;
        this.diff = diff;
    }

    public void setNode(Node<T> node) {
        this.node = node;
    }

    public void setdiff(int diff) {
        this.diff = diff;
    }
}
