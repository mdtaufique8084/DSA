class Solution {
    public void nextPermutation(int[] arr) {
        int n=arr.length;
        int index=-1;
        // Step -1 is find the first element index from right where arr[i]<arr[i+1]
        for(int i=n-2;i>=0;i--){
            if(arr[i]<arr[i+1]){
                index=i;
                break;
            }
        }

        // step -2 ,if index=-1 (not matched the above condition) then reverse the whole array

        if(index==-1){
            reverse(arr,0,n-1);
            return;
        }

        // step 3 - find the elemnt from right who is greater then arr[index] and swap arr[i] and arr[index] and stop the execution.
        
        for (int i=n-1;i>=index;i--){
            if(arr[i]>arr[index]){
                int temp=arr[i];
                arr[i]=arr[index];
                arr[index]=temp;
                break;
            }
        }

        // step 4- reverse the array from index+1 to n-1

        reverse(arr,index+1,n-1);
    }
    private void reverse(int[] arr,int st,int end){
        while(st<end){
            int temp=arr[st];
            arr[st]=arr[end];
            arr[end]=temp;
            st++;
            end--;
        }
    }
}