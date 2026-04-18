public class Zad2 {
    public static void main(String []args){
        int arrs[][] = new int[7][];
        arrs[0] = new int[]{1, -3, 0, 5, 8, 0};
        arrs[1]= new int[]{1, 2, 3};
        arrs[2] = new int[]{1, 1, 1, 1, 1, 0, 0, 0};
        arrs[3] = new int[10]; arrs[3]=randomNumbers(10);
        arrs[4] = new int[]{10101};
        arrs[5] = new int[0];

        for(int p=0; p<arrs.length; p++){
            System.out.println(p+1 + ":");
            int [][] ans = longestGrowingSubstrings(arrs[p]);

            if(ans!=null) {
                if(ans.length==1){
                    System.out.println(ans[0][0]);
                }

                else {
                    for (int i = 0; i < ans.length; i++) {
                        if(ans[i][0]!=ans[i][1]){
                            int j=1;
                            System.out.print(ans[i][0] + " ");

                            while(j<ans[i].length && ans[i][j]>ans[i][j-1]){
                                System.out.print(ans[i][j] + " ");
                                j++;

                            }
                            System.out.print("\n");
                        }
                        else{
                            break;
                        }
                    }
                }
            }
            System.out.println();
            System.out.println(growingSubstringSpan(arrs[p]) +"\n");
        }
    }
    public static int[][] longestGrowingSubstrings(int []numbers){
        if(numbers==null){
            System.out.println("Tablica nie istnieje");
            return null;
        }
        if(numbers.length==0){
            System.out.println("Tablica dlugosci 0");
            return null;
        }
        int k=0, l=0, ans[][] = new int [numbers.length][numbers.length];
        ans[0][0]=numbers[0];
        for(int i=1; i<numbers.length; i++){
            if(numbers[i]>numbers[i-1]){
                l++;
            }
            else{
                for(int j=l+1; j<ans[i].length; j++){
                    ans[k][j]=ans[k][l]-1;
                }
                l=0; k++;
            }
            ans[k][l]=numbers[i];
        }
        for(int i=l+1; i<ans[k].length; i++){
            ans[k][i]=ans[k][l]-1;
        }

        return ans;
    }

    public static int growingSubstringSpan(int [] numbers){
        if(numbers==null){
            System.out.println("Tablica nie istnieje (substring)");
            return -1;
        }
        if(numbers.length==0){
            return 0;
        }
        int maxl = -1, minl=numbers.length+1, l=1;
        for(int i=1; i<numbers.length; i++){
            if(numbers[i]>numbers[i-1]){
                l++;
            }
            else{
                maxl=Math.max(maxl, l);
                minl=Math.min(minl, l);
                l=1;
            }
        }
        maxl=Math.max(maxl, l);
        minl=Math.min(minl, l);
        return maxl-minl;
    }

    public static int []randomNumbers(int n){
        int[] tab = new int [n];
        for(int i=0; i<tab.length; i++){
            tab[i]= (int)((Math.random()-0.5)*30);
        }
        return tab;
    }
}
