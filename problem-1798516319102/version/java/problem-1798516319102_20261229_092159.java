// Last updated: 12/29/2026, 9:21:59 AM
1class Solution {
2    public int removeElement(int[] nums, int val) {
3        int curr = 0;
4        for(int i = 0;i<nums.length;i++){
5            if(nums[i] != val){
6                nums[curr] = nums[i];
7                curr++;
8            }
9        }
10        return curr;
11    }
12}