class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int res = 0;
        int ones = 0;

        for(int n : nums) {
            if(n == 1) {
                ones++;
            } else {
                if(ones > res)  res = ones;
                ones = 0;
            }
        }

        return Math.max(ones, res);
    }
}