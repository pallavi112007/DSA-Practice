class Solution {
    public int solve(int n, String s) {
        HashSet<Character> set = new HashSet<>();
        HashSet<Character> set1 = new HashSet<>();

        int count = 0;
        int ans = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (set.contains(ch)) {
                set.remove(ch);
                count--;
            }
            else if (set1.contains(ch)) {
                set1.remove(ch);
            }
            else if (count < n) {
                set.add(ch);
                count++;
            }
            else if (!set1.contains(ch)) {
                set1.add(ch);
                ans++;
            }
        }

        return ans;
    }
}
