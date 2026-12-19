class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = firstIndex(nums,target);
        int second = secondIndex(nums,target);
        return new int[]{first,second};
    }
    private int firstIndex(int[] nums, int target){
        int low = 0;
        int high = nums.length - 1;
        int ans =-1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            if(nums[mid]==target){
                ans = mid;
                high=mid-1;
            }
            else if(nums[mid]<target){
                low=mid+1;
            }
            else{
                high = mid-1;
            }
        }
        return ans;
    }
     private int secondIndex(int[] nums, int target){
        int low = 0;
        int high = nums.length - 1;
        int ans =-1;
        while (low <= high) {
            int mid = (low + high) >>> 1;

            if(nums[mid]==target){
                ans = mid;
                low=mid+1;
            }
            else if(nums[mid]<target){
                low=mid+1;
            }
            else{
                high = mid-1;
            }
        }
        return ans;
    }
}