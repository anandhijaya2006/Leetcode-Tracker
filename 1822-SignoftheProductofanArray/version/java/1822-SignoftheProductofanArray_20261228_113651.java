// Last updated: 12/28/2026, 11:36:51 AM
1class Solution {
2    public int arraySign(int[] nums) {
3        int product = 1;
4       for(int i = 0;i<nums.length;i++){
5        if(nums[i] == 0) return 0;
6
7        if(nums[i] >0){
8            nums[i] = 1;
9        }else if(nums[i] <0){
10            nums[i] = -1;
11        }
12        product*=nums[i];
13       }
14       return product;
15    }
16}