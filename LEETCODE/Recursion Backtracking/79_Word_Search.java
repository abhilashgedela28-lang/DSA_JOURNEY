class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i = 0;i<board.length;i++){
            for(int j = 0;j<board[0].length;j++){
                if(dfs(i,j,board,0,word)){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean dfs(int i,int j,char[][] bd,int ind,String word){
        if(ind == word.length()){
            return true;
        }
        if(i < 0 || i >= bd.length || j < 0 || j >= bd[0].length){
            return false;
        }
        if(bd[i][j] != word.charAt(ind)){
            return false;
            
        }
        char ch = bd[i][j];
        bd[i][j] ='#';
        boolean f =  dfs(i+1,j,bd,ind+1,word) ||
            dfs(i,j+1,bd,ind+1,word)||
            dfs(i-1,j,bd,ind+1,word)||
            dfs(i,j-1,bd,ind+1,word);

        bd[i][j] = ch;
        return f;
    }
}