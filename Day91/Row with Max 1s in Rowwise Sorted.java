class Solution {
    public int rowWithMax1s(int[][] arr) {
        // code here
        int n=-1;
        int max=0;
        for(int i=0;i<arr.length;i++)
        {
            int count=0;
            for(int j=0;j<arr[0].length;j++)
            {
                if(arr[i][j]==1)
                {
                    count++;
                }
            }
            if(max<count)
            {
                max=count;
                n=i;
            }
        }
        return n;
    }
};
