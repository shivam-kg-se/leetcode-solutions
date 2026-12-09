class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int maxe = nums[0];
        int mine = nums[0];
        int maxs = nums[0];
        int mins = nums[0];
        int ans = nums[0];
        for(int i=1;i<nums.length;i++){
            int v1 = nums[i];
            maxe = Math.max(v1,v1+maxe);
             mine = Math.min(v1,v1+mine);
             maxs = Math.max(maxe,maxs);
             mins = Math.min(mine,mins);
            ans += v1;
        }
        if(maxs<0){
            return maxs;
        }
        return Math.max(maxs,ans-mins);
    }
}