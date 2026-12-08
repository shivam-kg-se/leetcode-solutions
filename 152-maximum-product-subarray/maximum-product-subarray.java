class Solution {
    public int maxProduct(int[] nums) {
        int bmaxs=nums[0];
        int bmins = nums[0];
        int ans = nums[0];
        for(int i=1;i<nums.length;i++){
            int v1 = nums[i];
            int v2 = bmaxs*nums[i];
            int v3 = bmins*nums[i];
            bmaxs = Math.max(v1,Math.max(v2,v3));
            bmins = Math.min(v1,Math.min(v2,v3));
            ans= Math.max(ans,Math.max(bmaxs,bmins));

        }
        return ans;
    }
}