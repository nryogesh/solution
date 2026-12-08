class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int a=0;
        for(int i=0;i<arr.length;i++){
            int b=((i+1)*(arr.length-i)+1)/2;
            a+=arr[i]*b;
        }
        return a;
    }
}