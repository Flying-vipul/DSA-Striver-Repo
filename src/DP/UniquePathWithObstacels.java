package DP;

public class UniquePathWithObstacels {


    public int method(int[][] input){


        if(  input == null ||  input.length  == 0 || input[0].length == 0 || input[0][0] == 1) return 0;
        int m = input.length;
        int n = input[0].length;
        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j] = -1;
            }
        }
        return helper(input,dp,m-1,n-1);
    }

    private int helper(int[][] input ,int[][] dp , int row , int col){

        if(row == 0 && col ==0){
            return 1;
        }

        if(row < 0 || col < 0 ){
            return 0;
        }
        if(dp[row][col] != -1) return dp[row][col];
        if(input[row][col] == 1) return 0;

        int left = helper(input,dp, row, col-1);
        int up  = helper(input,dp ,row-1,col);

        return dp[row][col] = left+up;
    }

}
