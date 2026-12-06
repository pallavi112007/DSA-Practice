class Solution {
    public int romanToInteger(String s) {
        int sum=0;
        for(int i=0;i<s.length();i++)
        {
            int n=value(s.charAt(i));
            if(i<s.length()-1 && n<value(s.charAt(i+1)))
            {
                sum-=n;
            }
            else
            {
                sum+=n;
            }
        }
        return sum;
    }
        public int value(char ch)
        {
            if(ch=='I')
            {
                return 1;
            }
            else if(ch=='V')
            {
                return 5;
            }
            else if(ch=='X')
            {
                return 10;
            }
            else if(ch=='L')
            {
                return 50;
            }
            else if(ch=='C')
            {
                return 100;
            }
            else if(ch=='D')
            {
                return 500;
            }
            else
            {
                return 1000;
            }
        }
        
}
