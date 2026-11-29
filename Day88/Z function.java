class Solution {
    public List<Integer> search(String text, String pattern) {
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<=text.length()-pattern.length();i++)
        {
            int count=0;
            for(int j=0;j<pattern.length();j++)
            {
                if(text.charAt(i+j)!=pattern.charAt(j))
                {
                    count++;
                    break;
                }
            }
            if(count==0)
            {
                list.add(i);
            }
        }
        return list;
    }
}
