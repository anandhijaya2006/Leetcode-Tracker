// Last updated: 12/29/2026, 6:30:53 PM
1class Solution {
2    public int maxArea(int[] height) {
3        int left = 0;
4    int right = height.length - 1;
5
6    int maxWater = 0;
7
8    while (left < right) {
9
10        int width = right - left;
11
12        int h = Math.min(height[left], height[right]);
13
14        int area = width * h;
15
16        maxWater = Math.max(maxWater, area);
17
18        if (height[left] < height[right]) {
19            left++;
20        } else {
21            right--;
22        }
23    }
24
25    return maxWater;
26}
27
28    }
29