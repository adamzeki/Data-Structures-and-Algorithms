public class Zad1 {
    public static void main(String[] args) {
        drawZigZag(-1, 5);
        drawZigZag(1, -5);
        drawZigZag(0, 5);
        drawZigZag(14, 4);
        drawZigZag(0, 0);
        drawZigZag(5, 0);
        System.out.println("BRIDGE: ");
        drawBridge(-1);
        drawBridge(0);
        drawBridge(1);
        drawBridge(2);
        drawBridge(3);
        drawBridge(4);
        drawBridge(10);
    }

    public static void drawZigZag(int n, int l) {
        if(n<0 || l<0){
            System.out.println("Wprowadzono ujemne wartosci");
            return;
        }
        if (l == 0) {
            for(int i=0; i<n; i++){
                System.out.println("");
            }
        }
        else {
            int k=0;
            boolean c=false;

            for (int i = 0; i<n; i++) {
                //System.out.print(k + " ");

                for(int j=0; j<k; j++) System.out.print(" ");
                for (int j = 0; j<l; j++) System.out.print("X");
                System.out.println();
                if(!c) k++;
                else k--;

                if(k==l-1) c=true;
                else if(k==0) c=false;
            }
        }
    }

    public static void drawBridge(int n){
        if(n<0){
            System.out.println("Wprowadzono ujemna wartosc mostu");
            return;
        }
        int w = 1 + (n-1)*2;
        for(int i=0; i<n-2; i++){
            for(int j=0; j<w; j++){
                if(j==0 || j==w-1) System.out.print("I");
                else if(j==i) System.out.print("\\");
                else if(j==w-i-1) System.out.print("/");
                else System.out.print(" ");
            }
            System.out.print("\n");
        }
        for(int i=0; i<w; i++) System.out.print("X");
        System.out.print("\n");
        for(int i=0; i<w; i++){
            if((i==0 || i==w-1) && w!=1) System.out.print("I");
            else System.out.print(" ");
        }
        System.out.println("\n");
    }
}