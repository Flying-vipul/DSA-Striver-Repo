package DP;

public class NinjaTraining {

    // matrix[i][0] = running;
    // matrix[i][1] = flying;
    // matrix[i][2] = cycling;
    public int method(int[][] matrix){

        int rows = matrix.length;

        return helper(matrix,rows-1,3);

    }


    private int helper(int[][] matrix, int day, int lastActivity){

        if(day ==0){
            int max =0;
            for(int i=0;i<2;i++){
                if(lastActivity != i ){

                }
            }
        }

        int max =0;
        for(int i =0 ;i<2;i++){
            if(lastActivity != i){
                helper(matrix,day-1,i);
                max = Math.max(max, matrix[day][i]);
            }
        }
    }

}
