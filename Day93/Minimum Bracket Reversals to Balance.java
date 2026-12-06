class Solution {
    public int countMinReversals(String s) {
        Stack<Character> st=new Stack<>();
        if (s.length() % 2 != 0) {
                    return -1;
                }
        for(int i=0;i<s.length();i++)
        {
            if(!st.isEmpty() && (s.charAt(i)=='}' && st.peek()=='{'))
            {
                st.pop();
            }
            else
            {
                st.push(s.charAt(i));
            }
        }
        int op=0,cl=0;
        while(!st.isEmpty())
        {
            char ch=st.pop();
            if(ch=='{')
            {
                op++;
            }
            else
            {
                cl++;
            }
        }
        return (op+1)/2+(cl+1)/2;
    }
}
