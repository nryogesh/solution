class Solution {
    public int findMiddleIndex(int[] nums) {
        int t=0;
        for(int num:nums){
            t+=num;
        }
        int a=0;
        for(int i=0;i<nums.length;i++){
            if(a==t-a-nums[i]){
                return i;
            }
            a+=nums[i];
        }
        return -1;

    }
}