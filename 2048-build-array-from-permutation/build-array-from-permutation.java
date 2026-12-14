class Solution {
    public int[] buildArray(int[] nums) {
        int h = nums.length;
        int[] ans = new int[h];
        for(int i = 0 ; i < h ; i++){
            ans[i] = nums[nums[i]];
        }
        return ans; 
    }
}