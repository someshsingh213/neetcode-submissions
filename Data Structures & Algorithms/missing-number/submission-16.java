class Solution {
    public int missingNumber(int[] nums) {
        int sum = ((nums.length+1) * nums.length)/2;
        int numSum = 0;
        for(int i = 0; i<nums.length; i++){
            numSum = numSum + nums[i];
        }
        return sum - numSum;
    }
}
