import java.util.Comparator;
public class Main {
    public static void main(String[] args) {
        Comparator<Integer> comp = Comparator.naturalOrder();
        MaxHeap<Integer> heap = new MaxHeap<>(comp);
        heap.add(10);
        System.out.println(heap.maximum());
        System.out.println(heap.maximum());
        heap.widePrint();
        heap.add(2115);
        heap.add(5);
        heap.add(45);
        heap.add(70);
        heap.add(100);
        heap.add(1);
        heap.add(30);
        heap.add(50);
        heap.widePrint();
        System.out.println();
        System.out.println(heap.maximum());
        System.out.println(heap.maximum());
        System.out.println(heap.maximum());
        System.out.println(heap.maximum());
    }
}