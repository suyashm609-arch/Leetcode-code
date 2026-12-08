class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int i = 0; i < n; i++) {
            total += nums[i];
        }
        long leftSum = 0;
        long min = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long leftAvg = leftSum / (i + 1);
            long rightAvg = 0;
            if (i != n - 1) {
                rightAvg = (total - leftSum) / (n - i - 1);
            }
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < min) {
                min = diff;
                ans = i;
            }
        }
        return ans;
    }
}