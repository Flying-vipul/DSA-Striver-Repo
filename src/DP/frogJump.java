package DP;

public class frogJump {

    public int method(int[] heights){

        int n = heights.length;

        if(n==1) return 0;
        if(n==2) return Math.abs(heights[0] - heights[1]);

        int[] dp = new int[n];
        dp[0] =0;
        dp[1] = Math.abs(heights[0] - heights[1]);

        for(int i =2;i<n;i++){

            int ans1 = dp[i-1]+Math.abs(heights[i] - heights[i-1]);

            int ans2 = dp[i-2]+Math.abs(heights[i] - heights[i-2]);

            int curr = Math.min(ans1,ans2);

            dp[i] = curr;
        }

        return dp[n-1];

    }
}
