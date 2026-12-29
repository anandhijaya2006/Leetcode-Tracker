// Last updated: 12/29/2026, 9:25:52 PM
1class Solution {
2    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
3
4        if (nums1.length > nums2.length) {
5            return findMedianSortedArrays(nums2, nums1);
6        }
7
8        int n = nums1.length;
9        int m = nums2.length;
10        int totalLength = n + m;
11        
12        int half = (totalLength + 1)/2;
13        int low = 0;
14        int high = n;
15
16        while (low <= high) {
17            int cut1 = low + (high - low) / 2;
18            
19            int cut2 = half - cut1;
20
21            int maxLeft1 = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1];
22            int minRight1 = (cut1 == n) ? Integer.MAX_VALUE : nums1[cut1];
23            int maxLeft2 = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1];
24            int minRight2 = (cut2 == m) ? Integer.MAX_VALUE : nums2[cut2];
25
26            if (maxLeft1 <= minRight2 && maxLeft2 <= minRight1) {
27                if (totalLength % 2 == 0) {
28                    return (Math.max(maxLeft1, maxLeft2) + Math.min(minRight1, minRight2)) / 2.0;
29                } else {
30                    return (double) Math.max(maxLeft1, maxLeft2);
31                }
32            } 
33            else if (maxLeft1 > minRight2) {
34                high = cut1 - 1;
35            } else {
36                low = cut1 + 1;
37            }
38        }
39        
40        return 0.0;
41    }
42}