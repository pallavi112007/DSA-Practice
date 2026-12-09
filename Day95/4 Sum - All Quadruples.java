class Solution {
    public ArrayList<ArrayList<Integer>> fourSum(int[] arr, int target) {

        ArrayList<ArrayList<Integer>> outer = new ArrayList<>();
        HashSet<ArrayList<Integer>> ans = new HashSet<>();

        for(int i = 0; i < arr.length-3; i++)
        {
            for(int j = i+1; j < arr.length-2; j++)
            {
                HashSet<Integer> set = new HashSet<>();

                for(int k = j+1; k < arr.length; k++)
                {
                    long l = (long)target - arr[i] - arr[j] - arr[k];

                    if(set.contains((int)l))
                    {
                        ArrayList<Integer> list = new ArrayList<>();

                        list.add(arr[i]);
                        list.add(arr[j]);
                        list.add((int)l);
                        list.add(arr[k]);

                        Collections.sort(list);
                        ans.add(list);
                    }

                    set.add(arr[k]);
                }
            }
        }
        outer.addAll(ans);
        return outer;
    }
}
