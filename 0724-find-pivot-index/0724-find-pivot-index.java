class Solution {
    public int pivotIndex(int[] nums) {
        int totalSum =0;
        int n = nums.length;
        for(int i =0;i<n;i++){
            totalSum+=nums[i];
        }
        int left =0;
        for(int i =0 ; i<n;i++){
            int right = totalSum -nums[i]-left;
            if(left==right) return i;
            left+=nums[i];
        }
        return -1;
    }
}