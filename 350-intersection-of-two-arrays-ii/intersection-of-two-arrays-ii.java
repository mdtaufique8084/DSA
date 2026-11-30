class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> map=new HashMap<>();
        ArrayList<Integer> list=new ArrayList<>();
        for(int num1:nums1){
            map.put(num1,map.getOrDefault(num1,0)+1);
        }
        for(int num2:nums2){
            if(map.getOrDefault(num2,0)>0){
                list.add(num2);
                map.put(num2,map.get(num2)-1);
            }
        }
        int n=list.size();
        int[] res=new int[n];
        for(int i=0;i<n;i++){
            res[i]=list.get(i);
        }
        return res;
    }
}