// Last updated: 12/30/2026, 3:20:23 PM
1class Solution {
2    public int singleNumber(int[] nums) {
3        int res = 0;
4        for(int i = 0;i < nums.length;i++){
5            res = res^nums[i];
6        }
7        return res;
8
9        
10    }
11}