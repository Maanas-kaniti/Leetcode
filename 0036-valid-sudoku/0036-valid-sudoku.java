class Solution {

    public boolean isrow(char[][] board,int i , int j ,char ch){
        int count=0;
        for(int k = 0;k<board[i].length;k++){
            if(board[i][k]==ch) count++;
            if(count>1) return false;
        }
        return true;
    }

    public boolean iscol(char[][] board,int i , int j ,char ch){
        int count = 0;
        for(int k = 0;k<board[i].length;k++){
            if(board[k][j]==ch) count++; 
            if(count>1) return false;
        }
        return true;
    }

    public boolean isbox(char[][] board,int i , int j ,char ch){
        int m = 0; 
        int n = 0;
        if(i>=3) m = 3;
        if(i>=6) m = 6;
        if(j>=3) n = 3;
        if(j>=6) n = 6;
        int count = 0;
        for(int k = m;k<m+3;k++){
            for(int s = n;s<n+3;s++){
                if(board[k][s]==ch) count++;
                if(count>1) return false;
            }
        }
        return true;
    }

    public boolean isValidSudoku(char[][] board) {
        for(int i = 0;i<board.length;i++){
            for(int j = 0 ;j<board[0].length;j++){
                if(board[i][j]!='.'){
                    if(isrow(board,i,j,board[i][j]) && iscol(board,i,j,board[i][j]) && isbox(board,i,j,board[i][j])){
                        continue;
                    }
                    else return false;
                }
            }
        }
        return true;
    }
}