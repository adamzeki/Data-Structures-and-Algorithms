public class Main {
    public static void main(String[] args) {
        TwoWayLinkedList<Integer> list1 = new TwoWayLinkedList<>();
        TwoWayLinkedList<String> list2 = new TwoWayLinkedList<>();

        System.out.println(list1.contains(null));
        list1.add(0); list1.add(1); list1.add(2); list1.add(3); list1.add(4); list1.add(5);
        System.out.println(list1.contains(0));
        System.out.println(list1.front() + " " + list1.back());
        for(int i = 0; i < list1.size(); i++){
            System.out.print(list1.get(i) + " ");
        }
        System.out.println();

        list1.rotateLeft(11);
        for(int i = 0; i < list1.size(); i++){
            System.out.print(list1.get(i) + " ");
        }
        System.out.println();

        System.out.println(list1.removeValue(0));
        System.out.println(list1.removeValue(0));
        list1.add(3, 33);
        list1.add(6, 2115);
        list1.add(0, -12);
        for(int i = 0; i < list1.size(); i++){
            System.out.print(list1.get(i) + " ");
        }
        System.out.println();

        list1.set(5, 1234);
        list1.remove(1);
        list1.remove(1);
        list1.remove(0);
        list1.add(1, 45);
        for(int i = 0; i < list1.size(); i++){
            System.out.print(list1.get(i) + " ");
        }
        System.out.println();

        list1.clear();
        list1.rotateLeft(5);
        System.out.println(list1.front() + " " + list1.back());
        for(int i = 0; i < list1.size(); i++){
            System.out.print(list1.get(i) + " ");
        }
        System.out.println();

        list2.add("A");
        list2.rotateLeft(5000);
        System.out.println(list2.front() + " " + list2.back());
        System.out.println(list2.indexOf("A"));
        list2.add(0, "B");
        System.out.println(list2.front() + " " + list2.back());
        System.out.println(list2.indexOf("A"));
    }
}