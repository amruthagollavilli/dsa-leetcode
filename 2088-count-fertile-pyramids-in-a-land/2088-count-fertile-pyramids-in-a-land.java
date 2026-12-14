class Solution {
    private int CountValid(int[][] grid,boolean topdown){
        int m = grid.length;
        int n = grid[0].length;
        int[] curr =new int[n];
        int[] prev =new int[n];
        int ans = 0;
      int start = topdown ? 0:m-1;
      int end = topdown ?m : -1;
      int step = topdown?1:-1;
      for(int r = start ;r != end ;r += step){
        for(int c = 0 ;c < n;++c){
            if (grid[r][c] == 0) {curr[c] = 0;} // barren cell 
            else if(c == 0 || c == n -1){curr[c] = 1;} //edge cell
            else curr[c] = 1 + Math.min(prev[c-1], Math.min(prev[c], prev[c+1]));
            if(curr[c]>1){ans += curr[c] -1;} 
        }
        int[] temp = prev;
            prev = curr;
            curr = temp;
      }
      return ans;
    }
    public int countPyramids(int[][] grid) {
        int upward = CountValid(grid,true);
        int reverse = CountValid(grid,false);
        return upward + reverse;
    }
}