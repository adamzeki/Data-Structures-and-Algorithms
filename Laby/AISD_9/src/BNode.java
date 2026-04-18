import java.lang.reflect.Array;
import java.util.Comparator;
public class BNode<T> {
    private int t;
    private Comparator<T> comparator;
    private T [] keys;
    private BNode<T>[] children;
    private int n;
    private boolean leaf;
    Class<T> clazz;
    public BNode(int t, boolean leaf, Comparator<T> comparator, Class<T> clazz){
        this.t = t;
        this.leaf = leaf;
        this.comparator = comparator;
        this.clazz = clazz;
        this.keys = (T[]) new Object[2*t];
        this.children = new BNode[2*t+1];
        n = 0;
    }

    public void splitNode(int index, BNode<T> node){
        BNode<T> newNode = new BNode<>(t, node.isLeaf(), comparator, clazz);
        for(int i = 0; i < t-1; i++){
            newNode.getKeys()[i] = node.getKeys()[i+t+1]; //last t-1 keys
        }
        if(!node.isLeaf()){
            for(int i = 0; i < t; i++){
                newNode.getChildren()[i] = node.getChildren()[i+t+1]; //last t children
            }
        }
        newNode.setN(t-1);
        node.setN(t);
        for(int i = n; i > index; i--){
            children[i+1] = children[i];
        }
        children[index+1] = newNode;
        for(int i = n-1; i >= index; i--){
            keys[i+1] = keys[i];
        }
        keys[index] = node.getKeys()[t];
        n++;
    }

    public boolean nodeInsert(BNode<T> parent, int index, T value, BTree<T> tree){
        boolean baba = true;
        int i = posBinSearch(value);
        if(i == -1 || comparator.compare(keys[i], value) == 0){
            return false;
        }
        if(!leaf && children[i] != null){
            baba = children[i].nodeInsert(this, i, value, tree);
        }
        if(leaf){
            for(int j = n-1; j >= i; j--){
                keys[j+1] = keys[j];
            }
            keys[i] = value;
            n++;
        }
        if(n >= 2*t){
            if(parent != null) {
                parent.splitNode(index, this);
            }
            else{ //this == root
                BNode<T> newNode = new BNode<>(t, false, comparator, clazz);
                newNode.getChildren()[0] = this;
                tree.setRoot(newNode);
                newNode.splitNode(0, this);
            }
        }
        return baba;
    }

    public boolean noChildRootInsert(T value, BTree<T> tree){
        int b = posBinSearch(value);
        boolean baba = true;
        if(b == -1 || comparator.compare(keys[b], value) == 0){
            return false;
        }
        for(int i = n-1; i >= b; i--){
            //System.out.print(" " + i);
            keys[i+1] = keys[i];
        }
        keys[b] = value;
        n++;
        if(n >= 2*t){
            BNode<T> newNode = new BNode<>(t, false, comparator, clazz);
            newNode.getChildren()[0] = this;
            tree.setRoot(newNode);
            leaf = true;
            newNode.splitNode(0, this);
        }
        return baba;
    }

    public void nodeDelete(BNode<T> parent, int idx, T value, BTree<T> tree){
        int b = 0, e = n-1, m = 0;
        while(b <= e){
            m=(b+e)/2;
            if(comparator.compare(keys[m], value) < 0){
                b = m+1;
            }
            else if(comparator.compare(keys[m], value) == 0){
                break;
            }
            else{
                e = m-1;
            }
        }
        if(comparator.compare(keys[m], value) == 0){
            if(!leaf){//in an inner node
                Node_Idx<T> nid = children[m].findPredecessor();
                if(nid.node.getN() >= t){
                    keys[m] = nid.node.getKeys()[nid.idx];
                    children[m].nodeDelete(this, m, keys[m], tree);
                }
                else {
                    nid = children[m + 1].findSuccessor();
                    keys[m] = nid.node.getKeys()[nid.idx];
                    children[m + 1].nodeDelete(this, m, keys[m], tree);
                }
            }
            else{//in a leaf
                for(int i = m; i < n-1; i++){
                    keys[i] = keys[i+1];
                }
                n--;
            }
        }
        else{
            if(leaf){//value isnt in the tree
                return;
            }
            else{//keep going
                children[b].nodeDelete(this, b, value, tree);
            }
        }
        if(n < t-1 && this != tree.getRoot()){
            BNode<T> lBro = null;
            if(idx > 0) lBro = parent.getChildren()[idx-1];
            BNode<T> rBro = null;
            if(idx < parent.getN()) rBro = parent.getChildren()[idx+1];
            if(lBro != null && lBro.getN() >= t){
                parent.rightRotate(idx);
                return;
            }
            else if(rBro != null && rBro.getN() >= t){
                parent.leftRotate(idx);
                return;
            }
            else if(lBro!= null){
                parent.merge(idx-1);
                return;
            }
            parent.merge(idx);
            return;
        }
        else if(n == 0 && this == tree.getRoot()){
            tree.setRoot(children[0]);
            return;
        }
    }

    private void leftRotate(int index){
        BNode<T> lackingNode = children[index], rBrother = children[index+1];
        lackingNode.getKeys()[lackingNode.getN()] = keys[index];
        lackingNode.getChildren()[lackingNode.getN()+1] = rBrother.getChildren()[0];

        keys[index] = rBrother.getKeys()[0];

        for(int i = 0; i < rBrother.getN()-1; i++){
            rBrother.getKeys()[i] = rBrother.getKeys()[i+1];
        }
        for(int i = 0; i < rBrother.getN(); i++){
            rBrother.getChildren()[i] = rBrother.getChildren()[i+1];
        }
        lackingNode.changeN(1);
        rBrother.changeN(-1);
    }

    private void rightRotate(int index){
        BNode<T> lackingNode = children[index], lBrother = children[index-1];
        for(int i = lackingNode.getN(); i > 0; i--){
            lackingNode.getKeys()[i] = lackingNode.getKeys()[i-1];
        }
        for(int i = lackingNode.getN()+1; i > 0; i--){
            lackingNode.getChildren()[i] = lackingNode.getChildren()[i-1];
        }
        lackingNode.getKeys()[0] = keys[index-1];
        keys[index-1] = lBrother.getKeys()[lBrother.getN()-1];
        lackingNode.getChildren()[0] = lBrother.getChildren()[lBrother.getN()];

        lackingNode.changeN(1);
        lBrother.changeN(-1);
    }

    private void merge(int idx){
        BNode<T> lBrother = children[idx], rBrother = children[idx+1];
        BNode<T> newNode = new BNode<>(t, lBrother.isLeaf(), comparator, clazz);
        for(int i = 0; i < lBrother.getN(); i++){
            newNode.getKeys()[i] = lBrother.getKeys()[i];
        }
        if(!lBrother.isLeaf()){
            for(int i = 0; i < lBrother.getN()+1; i++){
                newNode.getChildren()[i] = lBrother.getChildren()[i];
            }
        }

        newNode.getKeys()[lBrother.getN()] = keys[idx];
        for(int i = 0; i < rBrother.getN(); i++){
            newNode.getKeys()[i+ lBrother.getN()+1] = rBrother.getKeys()[i];
        }
        if(!rBrother.isLeaf()) {
            for (int i = 0; i < rBrother.getN() + 1; i++) {
                newNode.getChildren()[i + lBrother.getN() + 1] = rBrother.getChildren()[i];
            }
        }
        newNode.setN(lBrother.getN() + 1 + rBrother.getN());
        //moving everything in parent node
        for(int i = idx; i < n-1; i++){
            keys[i] = keys[i+1];
        }
        for(int i = idx; i < n; i++){
            children[i] = children[i+1];
        }
        children[idx] = newNode;
        n--;
    }

    private Node_Idx<T> findPredecessor(){
        if(leaf){
            return new Node_Idx<>(this, n-1);
        }
        return children[n].findPredecessor();
    }

    private Node_Idx<T> findSuccessor(){
        if(leaf){
            return new Node_Idx<>(this, 0);
        }
        return children[0].findSuccessor();
    }

    public void nodeInOrderPrint(){
        int i = 0;
        for(i = 0; i < n; i++){
            if(!leaf && children[0] != null) {
                children[i].nodeInOrderPrint();
            }
            System.out.print(keys[i] + " ");
        }
        if(!leaf && children[0] != null) {
            children[i].nodeInOrderPrint();
        }
    }

    private int posBinSearch(T value){
        int b=0, e=n-1, m;
        while(b <= e){
            m = (b+e)/2;
            if(comparator.compare(keys[m], value) < 0){
                b = m+1;
            }
            else if(comparator.compare(keys[m], value) == 0){
                return -1;
            }
            else{
                e = m-1;
            }
        }
        return b;
    }

    public T[] getKeys() {
        return keys;
    }

    public BNode<T>[] getChildren() {
        return children;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    public boolean isLeaf() {
        return leaf;
    }

    public void changeN(int a){
        n += a;
    }

    public void printKeys(){
        System.out.print("[");
        for(int i = 0; i < n; i++){
            System.out.print(keys[i] + " ");
        }
        System.out.print("] ");
    }
}
