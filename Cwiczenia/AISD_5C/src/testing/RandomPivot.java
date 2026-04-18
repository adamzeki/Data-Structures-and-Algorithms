package testing;

import java.util.Random;

public class RandomPivot implements Pivot{
    public int pivot(int nFrom, int nTo){
        Random random = new Random();
        return nFrom + random.nextInt(nTo - nFrom);
    }
}
