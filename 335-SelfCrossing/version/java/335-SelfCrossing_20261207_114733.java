// Last updated: 12/7/2026, 11:47:33 AM
1class Solution {
2    public boolean isSelfCrossing(int[] x) {
3        if(x.length <= 3){
4            return false;
5        }
6        int i = 2;
7        while(i < x.length && x[i] > x[i-2]){
8            i++;
9        }
10        if(i >= x.length){
11            return false;
12        }
13        if((i >= 4 && x[i] >= x[i - 2]-x[i-4]) || (i == 3 && x[i] == x[i-2])){
14            x[i-1] -= x[i-3];
15        }
16        i++;
17        while (i < x.length){
18            if (x[i] >= x[i-2]){
19                return true;
20            }
21            i++;
22        }
23        return false;
24    }
25}