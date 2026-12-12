class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int [] ppSrt = new int[n], ppEnd = new int[n], ans = new int[n];
        ppSrt[0]= nums[0];
        for(int i =1; i<n;i++){
            ppSrt[i]= ppSrt[i-1] *nums[i];
        }
        ppEnd[n-1] = nums[n-1];
        for(int i = n-2; i>=0;i--){
            ppEnd[i] = ppEnd[i+1] * nums[i];
        }
        ans[0] = ppEnd[1];
        ans[n-1] = ppSrt[n-2];
        for(int i =1; i<n-1;i++){
            ans[i] = ppSrt[i-1] * ppEnd[i+1];
        }
        return ans;
    }
}