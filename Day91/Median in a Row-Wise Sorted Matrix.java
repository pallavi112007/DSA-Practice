class Solution {
    public int median(int[][] mat) {
        int max=0;
        int min=0;
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<mat.length;i++)
        {
            for(int j=0;j<mat[0].length;j++)
            {
                list.add(mat[i][j]);
            }
        }
        Collections.sort(list);
        int median=(list.size())/2;
        return list.get(median);
    }
}
