class Solution {
    ArrayList<Integer> findTwoElement(int arr[]) {

        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        int n = arr.length;

        for(int i = 0; i < n; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        int repeating = -1;
        int missing = -1;

        for(int i = 1; i <= n; i++) {

            if(map.getOrDefault(i, 0) == 2) {
                repeating = i;
            }

            if(map.getOrDefault(i, 0) == 0) {
                missing = i;
            }
        }

        list.add(repeating);
        list.add(missing);

        return list;
    }
}
