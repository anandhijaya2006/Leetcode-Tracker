// Last updated: 12/31/2026, 9:27:51 AM
1class Solution {
2    public String longestPalindrome(String s) {
3        int st = 0;
4        int ed = 0;
5        int ml = 0;
6        for(int i=0;i<s.length();i++){
7            int len1 = expand(s,i,i);
8            int len2 = expand(s,i,i+1);
9            ml = Math.max(len1,len2);
10            if(ml > ed - st){
11                st = i-(ml-1)/2;
12                ed = i+(ml)/2;
13            }
14            
15        }
16        return s.substring(st , ed+1);
17        
18    }
19    public static int expand(String s ,int i,int j){
20        while(i>=0 && j < s.length() && s.charAt(i) == s.charAt(j)){
21            i--;
22            j++;
23        }
24        return j-i-1;
25        }
26        
27}