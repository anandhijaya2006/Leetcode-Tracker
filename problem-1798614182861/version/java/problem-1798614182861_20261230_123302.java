// Last updated: 12/30/2026, 12:33:02 PM
1class Solution {
2    public List<List<Integer>> generate(int numRows) {
3        List<List<Integer>> lst = new ArrayList<>();
4        for(int i=0;i<numRows;i++){
5            List<Integer> sublst = new ArrayList<>();
6            for(int j=0;j<=i;j++){
7                if(j==0||j==i){
8                    sublst.add(1);
9                }
10                else{
11                    sublst.add(lst.get(i-1).get(j)+lst.get(i-1).get(j-1));
12                }
13            }
14            lst.add(sublst);
15        }
16        return lst;
17    }
18}