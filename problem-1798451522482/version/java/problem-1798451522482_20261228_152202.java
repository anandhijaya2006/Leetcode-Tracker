// Last updated: 12/28/2026, 3:22:02 PM
1class Solution {
2    public int maxProduct(int[] nums) {
3        int n = nums.length;
4        int r = 0;
5        for(int i=0;i<n;i++){
6            for(int j=i+1;j<n;j++){
7                r = Math.max(r,(nums[i]-1)*(nums[j]-1));
8            }
9        }
10        return r;
11    }
12}