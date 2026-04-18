package proper_approach;

public class Main {
    public static void main(String[] args) {
        OneWayCompressingList<Integer> lista = new OneWayCompressingList<>(4);
        lista.add(1);
        System.out.print(lista.get(0) + "\n");
        lista.add(2); lista.add(3);
        lista.add(4);
        lista.add(5);
        lista.add(6);
        lista.add(7);
        lista.add(8);
        //lista.add(0, -1);
        //lista.add(1, -2);
        //lista.add(5, -3);
        //Remove nie dziala
        //lista.remove(0);
        //lista.remove(1);
        //lista.remove(2);
        /*for(int i = 0; i < lista.size(); i++){
            System.out.print(lista.get(i) + " ");
        }
        System.out.println();*/
        //System.out.print(lista.indexOf(-1) + " " + lista.indexOf(-2) + " " + lista.indexOf(-3));
        for(int i = 0; i < lista.size(); i++){
            System.out.print(lista.get(i) + " ");
        }
        System.out.println();
    }
}