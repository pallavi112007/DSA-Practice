class Solution {
    public int findStepKeyIndex(int[] arr, int k, int x) {
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==x)
            {
                return i;
            }
        }
        return -1;
    }
}
