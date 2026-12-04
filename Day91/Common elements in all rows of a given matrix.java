// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.*;
class Main {
    public static void main(String[] args) {
         int[][] arr = {
            {1, 2, 1, 4, 8},
            {3, 7, 8, 5, 1},
            {8, 7, 7, 3, 1},
            {8, 1, 2, 7, 9}
        };
        int m=arr.length;
        int n=arr[0].length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr[0].length;i++)
        {
            map.put(arr[0][i],1);
        }
        for(int i=1;i<arr.length;i++)
        {
            for(int j=0;j<arr[0].length;j++)
            {
                if(map.containsKey(arr[i][j]) && map.get(arr[i][j])==i)
                {
                    map.put(arr[i][j],i+1);
                }
            }
        }
        for(int key:map.keySet())
        {
            if(map.get(key)==m)
            {
                System.out.print(key+" ");
            }
        }
    }
}
