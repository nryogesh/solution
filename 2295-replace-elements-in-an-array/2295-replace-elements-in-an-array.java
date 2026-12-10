class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> m=new HashMap<>();
        for(int i=operations.length-1;i>=0;i--)
            m.put(operations[i][0], m.getOrDefault(operations[i][1], operations[i][1]));

        for(int i=0;i<nums.length;i++){
            if(m.containsKey(nums[i]))
            nums[i]=m.get(nums[i]);
        }
        return nums;
    }
}
 