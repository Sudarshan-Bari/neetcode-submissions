class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int sum=(n*(n+1))/2;
        int totalsum=0;
        for(int i=0;i<nums.length;i++){
            totalsum=totalsum+nums[i];
        }
        return sum-totalsum;
    }
}
