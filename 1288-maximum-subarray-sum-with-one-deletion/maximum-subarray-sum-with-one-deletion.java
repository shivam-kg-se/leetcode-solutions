class Solution {
    public int maximumSum(int[] arr) {
        int nodelete = arr[0];
        int onedelete = 0;
        int ans = arr[0];
        for(int i=1;i<arr.length;i++){
            int v1 = arr[i];
            int temp1 = Math.max(v1,nodelete + arr[i]);
            int temp2 = Math.max(nodelete,onedelete + arr[i]);
            nodelete = temp1;
            onedelete = temp2;
            ans = Math.max(ans,Math.max(nodelete,onedelete));

        }
        return ans;
    }
}