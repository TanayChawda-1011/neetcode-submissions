class Solution {
    public int[] findDuplicates(int[] nums) {
        List<Integer> res = new ArrayList<>();

        for(int i = 0; i < nums.length; i++) {
            int x = Math.abs(nums[i]);

            if(nums[x - 1] < 0)
                res.add(x);
            else
                nums[x - 1] *= -1;
        }

        int[] ans = new int[res.size()];

        for(int i = 0; i < ans.length; i++) {
            ans[i] = res.get(i);
        }

        return ans;
    }
}
