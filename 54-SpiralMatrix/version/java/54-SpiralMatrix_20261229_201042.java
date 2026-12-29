// Last updated: 12/29/2026, 8:10:42 PM
1public class Solution {
2    public List<Integer> spiralOrder(int[][] matrix) {
3        List<Integer> res = new ArrayList<Integer>();
4        if(matrix.length == 0 || matrix[0].length == 0) return res;
5        
6        int top = 0;
7        int bottom = matrix.length-1;
8        int left = 0;
9        int right = matrix[0].length-1;
10        
11        while(true){
12            for(int i = left; i <= right; i++) res.add(matrix[top][i]);
13            top++;
14            if(left > right || top > bottom) break;
15            
16            for(int i = top; i <= bottom; i++) res.add(matrix[i][right]);
17            right--;
18            if(left > right || top > bottom) break;
19            
20            for(int i = right; i >= left; i--) res.add(matrix[bottom][i]);
21            bottom--;
22            if(left > right || top > bottom) break;
23            
24            for(int i = bottom; i >= top; i--) res.add(matrix[i][left]);
25            left++;
26            if(left > right || top > bottom) break;
27        }
28        
29        return res;
30    }
31    
32}