class Solution {
    public ArrayList<ArrayList<String>> anagrams(String[] arr) {
        HashMap<String,ArrayList<String>> map=new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            char[] ch=arr[i].toCharArray();
            Arrays.sort(ch);
            String s=new String(ch);
            if(!map.containsKey(s))
            {
                map.put(s,new ArrayList());
            }
            map.get(s).add(arr[i]);
        }
        return new ArrayList<>(map.values());
    }
}
