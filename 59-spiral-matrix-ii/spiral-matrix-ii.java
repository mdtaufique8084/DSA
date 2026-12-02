class Solution {
    public int[][] generateMatrix(int n) {
        int[][] spiral=new int[n][n];
        int dir=0; 
        int pe=1;
        /*
        dir=0 means left to right
        dir=1 means top to bottom
        dir=2 right to left
        dir=3 bottom to top
        */

        int top=0;
        int bottom=n-1;
        int left=0;
        int right=n-1;

        while(top<=bottom && left<=right){
            if(dir==0){
                // left to right
                for(int i=left;i<=right;i++){
                    spiral[top][i]=pe;
                    pe++;
                }
                top++;
            }
            else if(dir==1){
                // top to bottom
                for(int j=top;j<=bottom;j++){
                    spiral[j][right]=pe;
                    pe++;
                }
                right--;
            }
            else if(dir==2){
                // right to left
                for(int i=right;i>=left;i--){
                    spiral[bottom][i]=pe;
                    pe++;
                }
                bottom--;
            }
            else if(dir==3){
                // bottom to top
                for(int j=bottom;j>=top;j--){
                    spiral[j][left]=pe;
                    pe++;
                }
                left++;
            }
            dir++;
            if(dir==4){
                dir=0;
            }
        }
        return spiral;
    }
}