// Last updated: 12/30/2026, 4:25:02 PM
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3        Arrays.sort(nums2);
4        Arrays.sort(nums1);
5        List<Integer> x = new ArrayList<>();
6        int i = 0, j = 0;
7        while (i < nums1.length && j < nums2.length) {
8            if (nums1[i] == nums2[j]) {
9                if (x.size() == 0 || x.get(x.size() - 1) != nums1[i]) {
10                    x.add(nums1[i]);
11                }
12                i++;
13                j++;
14            } else if (nums1[i] < nums2[j]) i++;
15            else j++;
16        }
17        int[] r = new int[x.size()];
18        for (int k = 0; k < r.length; k++) r[k] = x.get(k);
19        return r;
20    }
21}