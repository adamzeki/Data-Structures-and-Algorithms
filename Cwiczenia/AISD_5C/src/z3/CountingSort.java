package z3;

public class CountingSort {
    public static void sort(int arr[], int k){
        k++;
        int n = arr.length;
        int []pos = new int[k];
        int [] result = new int[n];
        for(int i = 0; i < k; i++){
            pos[i] = 0;
        }

        for(int i = 0; i < n; i++){
            pos[arr[i]]++;
        }
        pos[0]--;
        for(int i = 1; i < k; i++){
            pos[i] += pos[i-1];
        }
        System.out.print("Pos: ");
        printArray(pos);
        for(int i = 0; i < n; i++){
            result[pos[arr[i]]] = arr[i];
            pos[arr[i]]--;
            System.out.print("Result: ");
            printArray(result);
            System.out.print("Pos: ");
            printArray(pos);
        }
        for(int i = 0; i < n; i++){
            arr[i] = result[i];
        }
    }

    private static void printArray(int []arr){
        System.out.print("[");
        for(int i = 0; i < arr.length - 1; i++){
            System.out.print(arr[i] + ", ");
        }
        System.out.println(arr[arr.length - 1] + "]");
    }
}
