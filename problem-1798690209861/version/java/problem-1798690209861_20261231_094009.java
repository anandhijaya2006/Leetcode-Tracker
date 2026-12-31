// Last updated: 12/31/2026, 9:40:09 AM
1class Solution {
2    public int countSubstrings(String s) {
3        int tc = 0;
4        if(s == null || s.length() == 0) return 0;
5        for(int i=0;i<s.length();i++){
6            tc += expand(s,i,i);
7        tc += expand(s,i,i+1);
8        }
9        
10        return tc;
11    }
12    private int expand(String s , int i ,int j){
13        int count = 0;
14        while(i >=0 && j < s.length() && s.charAt(i) == s.charAt(j)){
15
16        count++;
17        i--;
18        j++;
19        }
20        return count;
21
22    }
23    
24}