class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int res = 0;
        int ones = 0;

        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == 1) {
                ones++;
                res = Math.max(res, ones);
            } else {
                ones = 0;
            }
        }

        return res;
    }
}