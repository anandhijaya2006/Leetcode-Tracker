// Last updated: 12/7/2026, 4:05:44 PM
1class Solution {
2    public int minSubArrayLen(int target, int[] nums) {
3        int left = 0;
4        int minlen = Integer.MAX_VALUE;
5        int sum = 0;
6        for(int right = 0;right<nums.length;right++){
7            sum += nums[right];
8            while(sum >= target){
9                minlen = Math.min(right-left+1,minlen);
10                sum -= nums[left];
11                left++;
12                
13            }
14        }
15        return(minlen == Integer.MAX_VALUE)?0:minlen;
16    }
17}