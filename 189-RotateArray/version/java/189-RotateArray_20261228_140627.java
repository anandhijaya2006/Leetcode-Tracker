// Last updated: 12/28/2026, 2:06:27 PM
1class Solution {
2    public void reverse(int[] arr, int st, int ed) {
3        while(st < ed){
4            int t = arr[st];
5            arr[st] = arr[ed];
6            arr[ed] = t;
7            st++;
8            ed--;
9        }
10    }
11    public void rotate(int[] nums,int k){
12        int n = nums.length;
13        k %= n;
14        reverse(nums,0,n-1);
15        reverse(nums,0,k-1);
16        reverse(nums,k,n-1);
17    }
18}