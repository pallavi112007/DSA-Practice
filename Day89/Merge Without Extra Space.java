class Solution {
    public void mergeArrays(int a[], int b[]) {
        // code here
        int arr[]=new int[a.length+b.length];
        for(int i=0;i<a.length;i++)
        {
            arr[i]=a[i];
        }
        
        int j=a.length;
        for(int i=0;i<b.length;i++)
        {
            arr[j]=b[i];
            j++;
        }
        Arrays.sort(arr);
        for(int i=0;i<a.length;i++)
        {
            a[i]=arr[i];
        }
        int k=a.length;
        for(int i=0;i<b.length;i++)
        {
            b[i]=arr[k];
            k++;
        }
        
    }
}
