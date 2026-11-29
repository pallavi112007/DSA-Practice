
import java.util.*;

class Solution {
    ArrayList<Integer> arr = new ArrayList<>();

    void isprimee(int i) {
        int count = 0;

        for (int j = 2; j <= Math.sqrt(i); j++) {
            if (i % j == 0) {
                count++;
                break;
            }
        }

        if (count == 0) {
            arr.add(i);
        }
    }

    public ArrayList<Integer> primeTillN(int n) {
        arr.clear();

        for (int i = 2; i <= n; i++) {
            isprimee(i);
        }

        return arr;
    }
}
