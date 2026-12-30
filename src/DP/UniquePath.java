package DP;

public class UniquePath {


    public int method(int n, int m){

        if(n <= 0 || m <= 0 ){
            return 0;
        }
        if(n == 1 && m == 1){
            return 1;
        }
        int[][] dp = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                dp[i][j] = -1;
            }
        }
        return helper(dp,n-1,m-1);


    }

    private int helper(int[][] dp  , int row, int col){

        if(row == 0 && col == 0){
            return 1;
        }

        if(row < 0 || col < 0 ){
            return 0;
        }
        if(dp[row][col] != -1) return dp[row][col];
        int up = helper(dp,row-1,col);
        int left = helper(dp,row, col-1);

        return dp[row][col] = up + left;
    }

    // tabulation
    public int method2(int m,int n){

        int[][] dp = new int[m][n];
        dp[0][0] = 1;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i == 0 && j==0) {
                    dp[0][0] = 1;
                }else{
                    int up = 0;
                    int left = 0;
                    if(i>0) up = dp[i-1][j];
                    if(j>0) left = dp[i][j-1];

                    dp[i][j] = up + left;
                }
            }
        }
        return dp[m-1][n-1];
    }
}
