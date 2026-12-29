// Last updated: 12/29/2026, 6:16:58 PM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int count = 0;
4        int maxcount = 0;
5        for(int i = 0;i<nums.length;i++){
6            if(nums[i] == 1){
7            count++;
8            maxcount = Math.max(count,maxcount);
9            }else{
10            count = 0;
11        }
12        }
13        return maxcount;
14
15    }
16}