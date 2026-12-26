class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        long sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
        }
        long total = (long)n*(n+1)/2;
        return (int)(total-sum);
    }
}