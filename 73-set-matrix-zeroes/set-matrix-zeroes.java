class Solution {
    public void setZeroes(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;

        int[][] copy=new int[m][n];

        // Making an actual copy
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                copy[i][j] = matrix[i][j];
            }
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]==0){
                    // set that row to zero
                    for(int k=0;k<n;k++){
                        copy[i][k]=0;
                    }
                    // set that col to zero
                    for(int k=0;k<m;k++){
                        copy[k][j]=0;
                    }
                }
            }
        }

        // Make an actual copy
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = copy[i][j];
            }
        }
    }
}