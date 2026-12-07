// Last updated: 12/7/2026, 2:53:33 PM
1class Solution {
2    public int totalFruit(int[] fruits) {
3        HashMap <Integer, Integer> map = new HashMap<>();
4        int left = 0;
5        int right = 0;
6        int mf = 0;
7        for(right = 0;right < fruits.length;right++){
8            map.put(fruits[right],map.getOrDefault(fruits[right],0)+1);
9            while(map.size() > 2){
10                map.put(fruits[left],map.get(fruits[left]) -1);
11                if(map.get(fruits[left]) == 0){
12                    map.remove(fruits[left]);
13                }
14                left++;
15            }
16            mf =Math.max(right-left+1,mf);
17        }
18        return mf;
19    }
20}