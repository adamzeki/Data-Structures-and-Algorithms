public class NodePrinter<T> implements NodeVisitor<T> {
    public void visit(Node<T> node){
        System.out.print(node.getKey() + "; ");
    }
}
