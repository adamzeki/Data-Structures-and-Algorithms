package bst;

public class BST {
    Node root;
    public BST(){
        root = null;
    }

    public BST(Node root){
        this.root = root;
    }

    public Node getRoot(){
        return root;
    }

    private void swapKeys(Node n1, Node n2){
        int t = n1.getKey();
        n1.setKey(n2.getKey());
        n2.setKey(t);
    }

    public void insert(int val){
        if(root == null){
            root = new Node(null, val);
            inOrderPrint(root);
            System.out.println();
            return;
        }

        Node currentNode = root;

        //System.out.println(val);
        while(currentNode != null){
            if(Integer.compare(val, currentNode.getKey()) <= 0){
                if(currentNode.hasLeft()) {
                    currentNode = currentNode.getLeft();
                }
                else{
                    currentNode.setLeft(new Node(currentNode, val));
                    inOrderPrint(root);
                    System.out.println();
                    return;
                }
            }
            else{
                if(currentNode.hasRight()) {
                    currentNode = currentNode.getRight();
                }
                else{
                    currentNode.setRight(new Node(currentNode, val));
                    inOrderPrint(root);
                    System.out.println();
                    return;
                }
            }
        }
    }

    public Node findNode(int val){
        if(root == null){
            return null;
        }

        Node currentNode = root;
        while(currentNode != null && Integer.compare(val, currentNode.getKey()) != 0){
            //System.out.print("2");
            if(Integer.compare(val, currentNode.getKey()) < 0){
                currentNode = currentNode.getLeft();
            }
            else{
                currentNode = currentNode.getRight();
            }
        }
        return currentNode;
    }

    public void preOrderPrint(Node currentNode){
        if(currentNode == null){
            return;
        }
        System.out.print(currentNode.getKey() + ", ");
        preOrderPrint(currentNode.getLeft());
        preOrderPrint(currentNode.getRight());
    }

    public void postOrderPrint(Node currentNode){
        if(currentNode == null){
            return;
        }
        postOrderPrint(currentNode.getLeft());
        postOrderPrint(currentNode.getRight());
        System.out.print(currentNode.getKey() + ", ");
    }

    public void inOrderPrint(Node currentNode){
        if(currentNode == null){
            return;
        }
        inOrderPrint(currentNode.getLeft());
        System.out.print(currentNode.getKey() + ", ");
        inOrderPrint(currentNode.getRight());
    }

    public Node treeMin(Node node){
        if(node.hasLeft()){
            return treeMin(node.getLeft());
        }
        return node;
    }

    public Node treeMax(Node node){
        if(node.hasRight()){
            return treeMax(node.getRight());
        }
        return node;
    }

    public Node successor(int val){
        Node node = findNode(val);
        if(node.hasRight()){
            return treeMin(node.getRight());
        }

        Node parent = node.getParent();
        while(parent != null && parent.getRight() == node){
            node = parent;
            parent = node.getParent();
        }
        return parent;
    }

    public void delete(int val){
        Node node = findNode(val);
        if(node.childCount() == 0){
            if(node == root){
                root = null;
                return;
            }
            node.getParent().removeChild(node);
            inOrderPrint(root);
            System.out.println();
            return;
        }

        if(node.childCount() == 1){
            Node child;
            if(node.hasLeft()){
                child = node.getLeft();
            }
            else{
                child = node.getRight();
            }

            child.setParent(node.getParent());
            if(node.getParent() != null) {
                if (node.getParent().getLeft() == node) {
                    node.getParent().setLeft(child);
                } else {
                    node.getParent().setRight(child);
                }
            }
            inOrderPrint(root);
            System.out.println();
            return;
        }

        if(node.childCount() == 2){
            Node successor = successor(node.getKey());
            int t = successor.getKey();
            delete(t);
            node.setKey(t);
            inOrderPrint(root);
            System.out.println();
        }
    }

    public int nodeCount(Node node){
        if(node == null){
            return 0;
        }
        int a = 0, b = 0;
        a = nodeCount(node.getLeft());
        b = nodeCount(node.getRight());
        return a + b + 1;
    }

    public int treeHeight(Node node, int d){
        if(node == null){
            return d - 1;
        }
        int a = 0, b = 0;
        a = treeHeight(node.getLeft(), d+1);
        b = treeHeight(node.getRight(), d+1);
        return Math.max(a, b);
    }

    public int evenNodes(Node node){
        if(node == null){
            return 0;
        }
        int a = 0, b = 0;
        a = evenNodes(node.getLeft());
        b = evenNodes(node.getRight());

        if(node.getKey() % 2 == 0){
            return a + b + 1;
        }
        return a + b;
    }

    public int singleChildNodes(Node node){
        if(node == null){
            return 0;
        }
        int a = 0, b = 0;
        a = singleChildNodes(node.getLeft());
        b = singleChildNodes(node.getRight());

        if(node.childCount() == 1){
            return a + b + 1;
        }
        return a + b;
    }

    public int oneBrotherNodes(Node node){
        if(node == null){
            return 0;
        }

        int a = 0, b = 0;
        a = singleChildNodes(node.getLeft());
        b = singleChildNodes(node.getRight());
        if(node.childCount() == 2){
            return a + b + 2;
        }
        return a + b;
    }

    // Możesz to zrobić używając nowego obiektu (np MaxSequence), ktory bedzie przechowywal node'a, jego dlugosc sekwencji i cos jeszcze (?)
    /*public Node longestOneBrotherSequence(Node node){
        if(root == null){
            return null;
        }
    }

    private int findSequence(Node currentNode, int currL, Node maxNode, int maxL){
        if(currentNode == null){
            if(currL)
            return currL;
        }

        if(currentNode.childCount() == 1){

        }
    }*/

    private class MaxNode{
        Node node;
        int length;

        public MaxNode(Node node, int length){
            this.node=node;
            this.length=length;
        }

        public Node getNode() {
            return node;
        }

        public void setNode(Node node) {
            this.node = node;
        }

        public int getLength() {
            return length;
        }

        public void setLength(int length) {
            this.length = length;
        }
    }
}
