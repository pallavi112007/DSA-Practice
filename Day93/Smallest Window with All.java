
class Solution {
    public static String minWindow(String s, String p) {

        if(s.length() < p.length())
            return "";

        int min = Integer.MAX_VALUE;
        int start = 0;

        for(int i = 0; i < s.length(); i++)
        {
            int[] freq = new int[128];

            for(int k = 0; k < p.length(); k++)
            {
                freq[p.charAt(k)]++;
            }

            int count = p.length();

            for(int j = i; j < s.length(); j++)
            {
                char ch = s.charAt(j);

                if(freq[ch] > 0)
                {
                    count--;
                }

                freq[ch]--;

                if(count == 0)
                {
                    if(j - i + 1 < min)
                    {
                        min = j - i + 1;
                        start = i;
                    }

                    break;
                }
            }
        }

        if(min == Integer.MAX_VALUE)
            return "";

        return s.substring(start, start + min);
    }
}
