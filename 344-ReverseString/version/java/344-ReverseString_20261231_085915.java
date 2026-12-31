// Last updated: 12/31/2026, 8:59:15 AM
1class Solution {
2    public void reverseString(char[] s) {
3        int st = 0;
4        int ed = s.length-1;
5        while(st < ed){
6           char temp = s[st];
7           s[st] = s[ed];
8           s[ed] = temp;
9           st++;
10           ed--; 
11        }
12    }
13}