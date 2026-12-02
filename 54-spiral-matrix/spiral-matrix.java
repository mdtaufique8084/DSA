class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> spiral=new ArrayList<>();
        int n=matrix.length; // row
        int m=matrix[0].length; // column

        int dir=0; 

        /*
        dir=0 means left to right
        dir=1 means top to bottom
        dir=2 right to left
        dir=3 bottom to top
        */

        int top=0;
        int bottom=n-1;
        int left=0;
        int right=m-1;

        while(top<=bottom && left<=right){
            if(dir==0){
                // left to right
                for(int i=left;i<=right;i++){
                    spiral.add(matrix[top][i]);
                }
                top++;
            }
            else if(dir==1){
                // top to bottom
                for(int j=top;j<=bottom;j++){
                    spiral.add(matrix[j][right]);
                }
                right--;
            }
            else if(dir==2){
                // right to left
                for(int i=right;i>=left;i--){
                    spiral.add(matrix[bottom][i]);
                }
                bottom--;
            }
            else if(dir==3){
                // bottom to top
                for(int j=bottom;j>=top;j--){
                    spiral.add(matrix[j][left]);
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