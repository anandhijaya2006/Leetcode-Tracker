// Last updated: 12/31/2026, 1:51:11 PM
1class Solution {
2    public int lengthOfLongestSubstring(String s) {
3        int i= 0;
4        int j=0;
5        int c=0;
6        HashSet <Character> set = new HashSet<>();
7        
8        for(j = 0;j<s.length();j++){
9            while(set.contains(s.charAt(j))){
10                set.remove(s.charAt(i));
11                i++;
12            }
13                set.add(s.charAt(j));
14                c = Math.max(c,(j -i + 1));
15            
16        }
17        return c;
18        
19    }
20}