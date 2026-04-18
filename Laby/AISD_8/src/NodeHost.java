public interface NodeHost<T> {
    public void accept(NodeVisitor<T> visitor);
}
