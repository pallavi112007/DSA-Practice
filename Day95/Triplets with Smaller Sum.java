class Solution {
    int countTriplets(int sum, int arr[]) {

        Arrays.sort(arr);
        int count = 0;

        for(int i = 0; i < arr.length-2; i++)
        {
            int k = arr.length-1;
            int j=i+1;
            while(j<k)
            {
                if(arr[i]+arr[j]+arr[k]<sum)
                {
                    count+=(k-j);
                    j++;
                }
                else
                {
                    k--;
                }
            }
        }
        return count;
    }
}
