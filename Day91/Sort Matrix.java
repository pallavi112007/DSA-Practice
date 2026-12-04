class Solution {
    public int[][] sortedMatrix(int mat[][]) {
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<mat.length;i++)
        {
            for(int j=0;j<mat.length;j++)
            {
                list.add(mat[i][j]);
            }
        }
        Collections.sort(list);
        int k=0;
        for(int i=0;i<mat.length;i++)
        {
            for(int j=0;j<mat.length;j++)
            {
                mat[i][j]=list.get(k);
                k++;
            }
        }
        return mat;
    }
};
