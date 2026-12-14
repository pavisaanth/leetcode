class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length * 2;
        int l = nums.length;
        int[] arr = new int[n] ;
        for(int i = 0 ; i < l ; i++){
            arr[i] = nums[i];
            arr[i+l] = nums[i];
        }
        return arr;
    }
}