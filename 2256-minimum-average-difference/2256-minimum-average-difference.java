class Solution {
    public int minimumAverageDifference(int[] nums) {
        long tsum = 0;
        for(int num : nums){
            tsum += num;
        }
        long leftsum = 0;
        int index = 0;
        long ans = Long.MAX_VALUE;
        for(int i = 0; i < nums.length; i++){
            leftsum += nums[i];
            long avg1 = leftsum / (i + 1);
            long rightsum = tsum - leftsum;
            long avg2 = 0;
            if(i != nums.length - 1){
                avg2 = rightsum / (nums.length - i - 1);
            }
            long diff = Math.abs(avg1 - avg2);
            if(diff < ans){
                ans = diff;
                index = i;
            }
        }
        return index;
    }
}