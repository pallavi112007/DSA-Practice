class Solution {
    public String countAndSay(int n) {
        String s="1";
        for(int k=1;k<n;k++)
        {
            StringBuilder st=new StringBuilder();
            int i=0;
            while(i<s.length())
            {
                int count=1;
                while(i+1<s.length() && s.charAt(i)==s.charAt(i+1))
                {
                    count++;
                    i++;
                }
                st.append(count);
                st.append(s.charAt(i));
                i++;
            }
            s=st.toString();
        }
        return s;
    }
}
