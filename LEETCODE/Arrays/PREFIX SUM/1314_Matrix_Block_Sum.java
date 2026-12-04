class Solution {
    public int[][] matrixBlockSum(int[][] mat, int k) {

        int r = mat.length;
        int c = mat[0].length;

        int[][] pre = new int[r][c];
        int[][] ans = new int[r][c];

        for(int i = 0;i<r;i++){
            for(int j = 0;j<c;j++){

                int top = (i-1>=0) ? pre[i-1][j]:0;
                int left = (j-1>=0)?pre[i][j-1]:0;
                int corner = (i-1>=0 && j-1>=0)?pre[i-1][j-1]:0;

                pre[i][j] = top+left-corner+mat[i][j];

            }
        }

        for(int i = 0;i<r;i++){
            for(int j = 0;j<c;j++){

                int r1 = (i-k >= 0)?i-k:0;
                int r2 = (i+k < r)?i+k:r-1;
                int c1 = (j-k >= 0)?j-k:0;
                int c2 = (j+k < c)?j+k:c-1;

                int top = (r1-1>=0)?pre[r1-1][c2]:0;
                int left = (c1-1>=0)?pre[r2][c1-1]:0;
                int corner = (r1-1>=0 && c1-1>=0)?pre[r1-1][c1-1]:0;

                ans[i][j] = pre[r2][c2]-top-left+corner;

            }
        }

        return ans;
    }
}