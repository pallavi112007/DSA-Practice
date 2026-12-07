class Solution {
    ArrayList<Integer> find(int arr[], int x) {
        // code here
        ArrayList<Integer> list=new ArrayList<>();
        int a=-1,b=-1;
        int count=0;
        for(int i=0;i<arr.length;i++)
        {
            if(count==0 && arr[i]==x)
            {
                count++;
                a=i;
            }
            else if(arr[i]==x)
            {
                b=i;
            }
        }
        if(a!=-1 && b==-1)
        {
            b=a;
        }
        list.add(a);
        list.add(b);
        return list;
    }
}
