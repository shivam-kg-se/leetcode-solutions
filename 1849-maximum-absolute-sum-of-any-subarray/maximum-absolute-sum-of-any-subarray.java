class Solution {
    public int maxAbsoluteSum(int[] nums) {
       int bmax = nums[0];
       int bmin = nums[0];
       int minres = nums[0];
       int maxres = nums[0];
        for(int i = 1 ; i<nums.length;i++){
           int v1 = nums[i];
           bmax = Math.max(v1,bmax+v1);
           bmin = Math.min(v1,bmin+v1);
           minres = Math.min(bmin,minres);
           maxres = Math.max(bmax,maxres);
        }
        return Math.max(maxres,Math.abs(minres));
    }
}