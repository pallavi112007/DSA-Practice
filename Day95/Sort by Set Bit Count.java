class Solution {
    ArrayList<Integer> sortBySetBitCount(int[] arr) {

       

        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            ans.add(arr[i]);
        }

        ans.sort((a, b) -> {
            int count1 = Integer.bitCount(a);
            int count2 = Integer.bitCount(b);
            return count2 - count1;
        });

        return ans;
    }
}
